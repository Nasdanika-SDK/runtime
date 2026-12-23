package org.nasdanika.sdk.runtime.tests.accounting;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.NoSuchFileException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountReference;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityGroup;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityReference;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.volume.GenericVolume;

/**
 * A ledger as a read-only generic volume: the account hierarchy as folders, the composite entries
 * of an account, such as years and statements, as folders in it, and other entries as files. The content at a path is the
 * element of the model itself, so whoever reads the volume gets the account, the statement or the
 * transaction, and not bytes.
 *
 * <pre>
 * Assets/My Bank/Checking                          an account
 * Assets/My Bank/Checking/2026/November            a statement
 * Assets/My Bank/Checking/2026/November/2026-10-31 Opening balance  its opening balance
 * Assets/My Bank/Checking/2026/November/2026-11-06 Direct deposit   a transaction
 * Assets/My Bank/Checking/2026-12-04 City Power    a current transaction
 * Commodities/Securities/S&amp;P 500 ETF           a commodity
 * </pre>
 *
 * A reference to an account is a link to it, as the volume module says non-containment references
 * of a model volume are. Children are read from the model when a folder is listed, so a statement
 * in a file of its own is loaded when it is opened.
 */
public class LedgerVolume implements GenericVolume<Object>, GenericVolume.Linked {

	/** The folder of the commodities of the ledger. */
	public static final String COMMODITIES = "Commodities";

	/**
	 * A folder that is not an element of the model: the commodities of a ledger.
	 *
	 * @param name What the folder is called
	 * @param elements What is in it
	 */
	public record Folder(String name, List<? extends EObject> elements) {

	}

	private final Ledger ledger;

	public LedgerVolume(Ledger ledger) {
		this.ledger = ledger;
	}

	public Ledger getLedger() {
		return ledger;
	}

	@Override
	public Optional<Entry> stat(String path) {
		return find(path).map(content -> entry(path, content));
	}

	@Override
	public List<Entry> list(String directory) throws IOException {
		Object content = find(directory).orElseThrow(() -> new NoSuchFileException(directory));
		String prefix = ".".equals(directory) ? "" : directory + "/";
		List<Entry> ret = new ArrayList<>();
		children(content).forEach((label, child) -> ret.add(entry(prefix + label, child)));
		return ret;
	}

	@Override
	public Object content(String path) {
		return find(path).orElseThrow(() -> new UncheckedIOException(new NoSuchFileException(path)));
	}

	@Override
	public boolean caseSensitive() {
		return true;
	}

	@Override
	public <T> Optional<T> capability(Class<T> type) {
		return type.isInstance(this) && type == GenericVolume.Linked.class ? Optional.of(type.cast(this)) : Optional.empty();
	}

	/** The path of the account a reference leads to, as a link. */
	@Override
	public String readLink(String path) throws IOException {
		if (content(path) instanceof AccountReference reference && reference.getTarget() != null) {
			String target = path(reference.getTarget());
			if (target != null) {
				return target;
			}
		}
		throw new IOException("Not a link: " + path);
	}

	/** The path of an element of the ledger, or null if it is not in the tree. */
	public String path(Object element) {
		if (element == ledger) {
			return ".";
		}
		if (!(element instanceof EObject eObject) || eObject.eContainer() == null) {
			return null;
		}
		Object parent = eObject.eContainer() == ledger && element instanceof AbstractCommodity ? children(ledger).get(COMMODITIES) : eObject.eContainer();
		String parentPath = parent instanceof Folder ? COMMODITIES : path(parent);
		if (parentPath == null) {
			return null;
		}
		for (Map.Entry<String, Object> child: children(parent).entrySet()) {
			if (child.getValue() == element) {
				return ".".equals(parentPath) ? child.getKey() : parentPath + "/" + child.getKey();
			}
		}
		return null;
	}

	private static Entry entry(String path, Object content) {
		Entry.Kind kind = content instanceof AccountReference ? Entry.Kind.LINK
				: content instanceof EntryContainer ? Entry.Kind.DIRECTORY
				: content instanceof org.nasdanika.sdk.runtime.models.core.accounting.Entry || content instanceof Commodity || content instanceof CommodityReference ? Entry.Kind.FILE
				: Entry.Kind.DIRECTORY;
		return new Entry(path, kind, -1, null, null);
	}

	private Optional<Object> find(String path) {
		Object content = ledger;
		if (!".".equals(path)) {
			for (String segment: path.split("/")) {
				content = children(content).get(segment);
				if (content == null) {
					return Optional.empty();
				}
			}
		}
		return Optional.of(content);
	}

	/**
	 * What is in a folder, by label: sub-accounts, then composite entries by name, then the other
	 * entries by date, for an account; composite entries, then the other entries, for a composite
	 * entry. Labels that would repeat get a number.
	 */
	private Map<String, Object> children(Object content) {
		Map<String, Object> ret = new LinkedHashMap<>();
		switch (content) {
			case Ledger l -> {
				for (AbstractAccount account: l.getAccounts()) {
					put(ret, account.getName(), account);
				}
				if (!l.getCommodities().isEmpty()) {
					put(ret, COMMODITIES, new Folder(COMMODITIES, l.getCommodities()));
				}
			}
			case Account account -> {
				for (AbstractAccount child: account.getAccounts()) {
					put(ret, child.getName(), child);
				}
				entries(account, ret);
			}
			case EntryContainer composite -> entries(composite, ret);
			case Folder folder -> {
				for (EObject element: folder.elements()) {
					put(ret, ((AbstractCommodity) element).getName(), element);
				}
			}
			case CommodityGroup group -> {
				for (AbstractCommodity commodity: group.getCommodities()) {
					put(ret, commodity.getName(), commodity);
				}
			}
			default -> { }
		}
		return ret;
	}

	/** Composite entries by name, in the order they are kept, then the other entries by date. */
	private static void entries(EntryContainer container, Map<String, Object> children) {
		List<org.nasdanika.sdk.runtime.models.core.accounting.Entry> others = new ArrayList<>();
		for (org.nasdanika.sdk.runtime.models.core.accounting.Entry entry: container.getEntries()) {
			if (entry instanceof EntryContainer) {
				put(children, entry.getName(), entry);
			} else {
				others.add(entry);
			}
		}
		others.sort(java.util.Comparator.comparing(org.nasdanika.sdk.runtime.models.core.accounting.Entry::getEffectiveDate, java.util.Comparator.nullsLast(java.util.Comparator.naturalOrder())));
		for (org.nasdanika.sdk.runtime.models.core.accounting.Entry entry: others) {
			put(children, label(entry), entry);
		}
	}

	/** An entry by its date and name, and its commodity where it is not the account's. */
	static String label(org.nasdanika.sdk.runtime.models.core.accounting.Entry entry) {
		StringBuilder label = new StringBuilder();
		if (entry.getEffectiveDate() != null) {
			label.append(entry.getEffectiveDate()).append(' ');
		}
		label.append(entry.getName() == null ? "Entry" : entry.getName());
		Account account = entry.getAccount();
		if (entry.getCommodity() != null && account != null && entry.getCommodity() != account.getDefaultCommodity()) {
			label.append(" [").append(entry.getCommodity().getCode()).append(']');
		}
		return label.toString();
	}

	/** A label as a segment of a path: no slashes, and a number where it would repeat. */
	private static void put(Map<String, Object> children, String label, Object child) {
		String segment = label == null || label.isBlank() ? "Unnamed" : label.replace('/', '-');
		if (".".equals(segment) || "..".equals(segment)) {
			segment = "_" + segment;
		}
		String unique = segment;
		for (int i = 2; children.containsKey(unique); ++i) {
			unique = segment + " (" + i + ")";
		}
		children.put(unique, child);
	}

}
