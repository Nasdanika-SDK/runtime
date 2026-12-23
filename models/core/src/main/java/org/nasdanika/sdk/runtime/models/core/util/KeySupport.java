package org.nasdanika.sdk.runtime.models.core.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import org.eclipse.emf.common.notify.Notifier;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * Keys of containment references. A list of contained elements that has keys names its elements in
 * URI fragments by them, as {@code @accounts[id='checking']}, and not by position, as
 * {@code @accounts.0}. A reference written in a file then survives elements added, removed and
 * reordered by hand.
 *
 * <p>A key that is missing, or that another element of the same list has, makes a fragment
 * ambiguous, and EMF resolves it to the first element that matches: a reference to the wrong
 * element, and no error. {@link #check(Notifier)} finds such keys, and
 * {@link #identify(Notifier, Function)} sets the missing ones.
 */
public final class KeySupport {

	static {
		CoreKeys.install(); // The keys of this module's models that Xcore does not generate
	}

	private KeySupport() {
	}

	/**
	 * Problems with the keys of the elements under a notifier: a resource set, a resource, or an
	 * object, which is included. An element whose key is missing, or the same as that of another
	 * element of its list, is named by its position in the list, which is unambiguous. Elements
	 * in other resources that are not loaded are not checked.
	 *
	 * @return one message per problem, empty if every keyed list names its elements uniquely
	 */
	public static List<String> check(Notifier notifier) {
		List<String> problems = new ArrayList<>();
		for (EObject container : containers(notifier)) {
			for (EReference reference : keyed(container)) {
				List<EObject> elements = elements(container, reference);
				Map<String, Integer> seen = new HashMap<>();
				for (int i = 0; i < elements.size(); ++i) {
					EObject element = elements.get(i);
					if (element.eIsProxy()) {
						continue;
					}
					String key = key(element, reference.getEKeys());
					if (key == null) {
						problems.add("No " + names(reference.getEKeys()) + ": " + position(container, reference, i));
					} else {
						Integer first = seen.putIfAbsent(key, i);
						if (first != null) {
							problems.add("The same " + names(reference.getEKeys()) + " " + key + " as " + position(container, reference, first) + ": " + position(container, reference, i));
						}
					}
				}
			}
		}
		return problems;
	}

	/**
	 * Sets the missing keys of the elements under a notifier, in lists with one key that is a text:
	 * the proposal for the element, with -2, -3 and so on appended if another element of the list
	 * has it. An element whose proposal is null or blank keeps its key missing.
	 *
	 * @return how many keys were set
	 */
	public static int identify(Notifier notifier, Function<EObject, String> proposal) {
		int count = 0;
		for (EObject container : containers(notifier)) {
			for (EReference reference : keyed(container)) {
				EList<EAttribute> keys = reference.getEKeys();
				if (keys.size() != 1 || keys.getFirst().isMany() || keys.getFirst().getEAttributeType().getInstanceClass() != String.class) {
					continue;
				}
				EAttribute key = keys.getFirst();
				List<EObject> elements = elements(container, reference);
				Set<Object> taken = new HashSet<>();
				for (EObject element : elements) {
					if (!element.eIsProxy() && element.eGet(key) != null) {
						taken.add(element.eGet(key));
					}
				}
				for (EObject element : elements) {
					if (element.eIsProxy() || element.eGet(key) != null) {
						continue;
					}
					String base = proposal.apply(element);
					if (base == null || base.isBlank()) {
						continue;
					}
					String candidate = base;
					for (int n = 2; taken.contains(candidate); ++n) {
						candidate = base + "-" + n;
					}
					element.eSet(key, candidate);
					taken.add(candidate);
					++count;
				}
			}
		}
		return count;
	}

	/**
	 * A text as a key: lower case, letters and digits, with dashes between runs of them. Null for
	 * null, and empty if nothing is left.
	 */
	public static String slug(String text) {
		return text == null ? null : text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
	}

	private static Set<EObject> containers(Notifier notifier) {
		// A set: in a resource set, an element in a file of its own is reached from its container and from its resource
		Set<EObject> ret = new LinkedHashSet<>();
		// Over a collection, the tree iterator walks resource sets, resources and objects, the object included
		for (Iterator<?> i = EcoreUtil.getAllContents(java.util.Collections.singleton(notifier), false); i.hasNext();) {
			if (i.next() instanceof EObject eObject) {
				ret.add(eObject);
			}
		}
		return ret;
	}

	private static List<EReference> keyed(EObject container) {
		List<EReference> ret = new ArrayList<>();
		for (EReference reference : container.eClass().getEAllContainments()) {
			if (reference.isMany() && !reference.getEKeys().isEmpty()) {
				ret.add(reference);
			}
		}
		return ret;
	}

	@SuppressWarnings("unchecked")
	private static List<EObject> elements(EObject container, EReference reference) {
		// Without resolving: a contained element in a file that is not loaded stays a proxy
		return ((InternalEList<EObject>) container.eGet(reference, false)).basicList();
	}

	private static String key(EObject element, List<EAttribute> keys) {
		StringBuilder ret = new StringBuilder();
		for (EAttribute attribute : keys) {
			Object value = element.eGet(attribute);
			if (value == null || (value instanceof List<?> list && list.isEmpty())) {
				return null;
			}
			ret.append(ret.isEmpty() ? "" : ", ").append('\'').append(value).append('\'');
		}
		return ret.toString();
	}

	private static String names(List<EAttribute> keys) {
		return String.join(", ", keys.stream().map(EAttribute::getName).toList());
	}

	private static String position(EObject container, EReference reference, int index) {
		URI uri = EcoreUtil.getURI(container);
		String fragment = uri.fragment();
		return uri.trimFragment() + "#" + (fragment == null || "/".equals(fragment) ? "/" : fragment) + "/@" + reference.getName() + "." + index;
	}

}
