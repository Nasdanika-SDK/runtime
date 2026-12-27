package org.nasdanika.sdk.runtime.models.diagram.util;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import org.eclipse.emf.common.notify.Notifier;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.diagram.Connection;
import org.nasdanika.sdk.runtime.models.diagram.DiagramElement;
import org.nasdanika.sdk.runtime.models.diagram.services.DiagramKeys;

/**
 * What programs that make diagrams need besides the model: ids.
 *
 * <p>The children and the ports of an element are known by their ids in references, such as those
 * of a connection to its source and its target. A child without an id has no reference that leads to
 * it: EMF writes {@code @children[id=null]}, and reads it as the first child without one. So a
 * diagram made by a program that does not set ids is to be identified before it is saved as XMI,
 * JSON or YAML, and {@link KeySupport#check(Notifier)} says whether something is still wrong.
 */
public final class DiagramSupport {

	static {
		DiagramKeys.install(); // The keys of the diagram model that Xcore does not generate
	}

	private DiagramSupport() {
	}

	/**
	 * Sets the missing ids of the elements under a notifier: a resource set, a resource, or an
	 * element. The root is not in a list, and stays as it is. A connection gets the ids of its ends,
	 * as customer-portal, and anything else its name, or the name of its class. An id that another
	 * diagram element under the notifier has gets -2, -3 and so on, whichever list it is in, since
	 * Draw.io and SVG need ids that are unique on a page. Accounts, work and the rest of what an
	 * element contains get theirs from {@link AccountingSupport#identify(Notifier)}.
	 *
	 * @return how many ids were set
	 */
	public static int identify(Notifier notifier) {
		Set<String> taken = ids(notifier);
		int count = KeySupport.identify(notifier, element ->
				element instanceof DiagramElement diagramElement && !(element instanceof Connection) ? unique(nameId(diagramElement), taken) : null);
		// After all ends have theirs
		count += KeySupport.identify(notifier, element ->
				element instanceof Connection connection ? unique(connectionId(connection), taken) : null);
		return count + AccountingSupport.identify(notifier);
	}

	private static Set<String> ids(Notifier notifier) {
		Set<String> ret = new HashSet<>();
		for (Iterator<?> i = EcoreUtil.getAllContents(Set.of(notifier), false); i.hasNext();) {
			if (i.next() instanceof DiagramElement element && element.getId() != null) {
				ret.add(element.getId());
			}
		}
		return ret;
	}

	private static String unique(String id, Set<String> taken) {
		String ret = id;
		for (int n = 2; !taken.add(ret); ++n) {
			ret = id + "-" + n;
		}
		return ret;
	}

	private static String nameId(DiagramElement element) {
		String name = KeySupport.slug(element.getName());
		return name == null || name.isEmpty() ? KeySupport.slug(element.eClass().getName()) : name;
	}

	private static String connectionId(Connection connection) {
		String source = connection.getSource() == null ? null : connection.getSource().getId();
		String target = connection.getTarget() == null ? null : connection.getTarget().getId();
		return source == null || target == null ? nameId(connection) : source + "-" + target;
	}

}
