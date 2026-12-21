package org.nasdanika.sdk.runtime.models.core.book;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.Action;
import org.nasdanika.sdk.runtime.models.core.iam.Effect;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;
import org.nasdanika.sdk.runtime.models.core.iam.Subject;

/**
 * Whether a subject may do something to an element, from the entries of the element alone. A
 * demonstration of what the entries mean, and not a policy engine: permissions of subjects and
 * entries of containers are not looked at, and entries that have to be computed are refused.
 */
final class Access {

	private Access() {
		// Static helpers
	}

	// tag::access[]
	static boolean allowed(Subject subject, Action action, AccessControlled element) {
		Set<Subject> identities = identities(subject);
		List<AccessControlEntry> entries = element.getAccessControl().stream()
				.map(Access::literal)
				.filter(entry -> meet(entry.getSubjects(), identities)) // <1>
				.filter(entry -> !meet(entry.getExcept(), identities))
				.filter(entry -> covers(entry, action))
				.toList();
		return entries.stream().noneMatch(entry -> entry.getEffect() == Effect.DENY) // <2>
				&& entries.stream().anyMatch(entry -> entry.getEffect() == Effect.ALLOW); // <3>
	}
	// end::access[]

	// tag::identities[]
	/** The subject, its groups, and the roles of all of them, however deep. */
	static Set<Subject> identities(Subject subject) {
		Set<Subject> identities = new LinkedHashSet<>();
		List<Subject> open = new ArrayList<>(List.of(subject));
		while (!open.isEmpty()) {
			Subject next = open.removeLast();
			if (identities.add(next)) {
				open.addAll(next.getRoles());
				next.getReferrers(IamPackage.Literals.GROUP__MEMBERS) // <1>
						.forEach(group -> open.add((Subject) group));
			}
		}
		return identities;
	}
	// end::identities[]

	/** Fails for an entry that says less, or more, than its lists of subjects and actions do. */
	private static AccessControlEntry literal(AccessControlEntry entry) {
		if (entry.getCondition() != null || entry.getTargetEvaluator() != null
				|| entry.getSubjectEvaluator() != null || entry.getActionEvaluator() != null
				|| !entry.getFeatures().isEmpty() || !entry.getOperations().isEmpty()) {
			throw new UnsupportedOperationException("Not evaluated: " + entry);
		}
		return entry;
	}

	// tag::covers[]
	/** A grant reaches the actions under the one it names. A denial is of that action alone. */
	private static boolean covers(AccessControlEntry entry, Action action) {
		return entry.getEffect() == Effect.ALLOW
				? entry.getActions().stream().anyMatch(granted -> EcoreUtil.isAncestor(granted, action))
				: entry.getActions().contains(action);
	}
	// end::covers[]

	private static boolean meet(Collection<?> one, Collection<?> other) {
		return !Collections.disjoint(one, other);
	}

}
