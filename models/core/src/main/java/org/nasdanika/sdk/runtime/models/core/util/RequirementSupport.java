package org.nasdanika.sdk.runtime.models.core.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.eclipse.emf.common.util.BasicEList;
import org.eclipse.emf.common.util.ECollections;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.models.core.related.Related;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;
import org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement;
import org.nasdanika.sdk.runtime.models.core.requirement.AcceptanceCriterion;
import org.nasdanika.sdk.runtime.models.core.requirement.Derivation;
import org.nasdanika.sdk.runtime.models.core.requirement.Requirement;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementCatalog;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementFactory;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;
import org.nasdanika.sdk.runtime.models.core.requirement.Verifiable;
import org.nasdanika.sdk.runtime.models.core.requirement.Verification;

/**
 * Operations of the requirement model. What leads from one element to another through several
 * relationships, such as who satisfies a concern in the end, is in {@link Traceability}.
 */
public final class RequirementSupport {

	private RequirementSupport() {
	}

	/** The requirement or the catalog that an element of a list of requirements stands for. Null if a reference leads nowhere. */
	public static AbstractRequirement resolve(AbstractRequirement requirement) {
		AbstractRequirement ret = requirement;
		Set<AbstractRequirement> seen = new HashSet<>();
		while (ret instanceof RequirementReference reference) {
			if (!seen.add(ret)) {
				return null; // References in a circle
			}
			ret = reference.getTarget();
		}
		return ret;
	}

	public static EList<Satisfaction> getSatisfactions(Satisfier satisfier) {
		return relationships(satisfier, Satisfaction.class);
	}

	public static EList<Derivation> getDerivations(Requirement requirement) {
		return relationships(requirement, Derivation.class);
	}

	static <T extends Relationship> EList<T> relationships(Related related, Class<T> type) {
		EList<T> ret = new BasicEList<>();
		for (Relationship relationship: related.getRelationships()) {
			if (type.isInstance(relationship)) {
				ret.add(type.cast(relationship));
			}
		}
		return ECollections.unmodifiableEList(ret);
	}

	/** Says that an element satisfies a requirement, a catalog of them, or a concern. */
	public static Satisfaction satisfy(Related source, EObject target) {
		Satisfaction ret = RequirementFactory.eINSTANCE.createSatisfaction();
		ret.setTarget(target);
		source.getRelationships().add(ret);
		return ret;
	}

	/** Says that a requirement, or a criterion of a decision, comes from something, such as a concern. */
	public static Derivation derive(Related source, EObject target) {
		Derivation ret = RequirementFactory.eINSTANCE.createDerivation();
		ret.setTarget(target);
		source.getRelationships().add(ret);
		return ret;
	}

	public static EList<Requirement> getAllRequirements(Satisfier satisfier) {
		Set<AbstractRequirement> seen = new LinkedHashSet<>();
		collect(satisfier.getRequirements(), seen);
		EList<Requirement> ret = new BasicEList<>();
		for (AbstractRequirement element: seen) {
			if (element instanceof Requirement requirement) {
				ret.add(requirement);
			}
		}
		return ECollections.unmodifiableEList(ret);
	}

	private static void collect(List<AbstractRequirement> requirements, Set<AbstractRequirement> accumulator) {
		for (AbstractRequirement element: requirements) {
			AbstractRequirement resolved = resolve(element);
			if (resolved != null && accumulator.add(resolved)) {
				collect(parts(resolved), accumulator);
			}
		}
	}

	/** What a requirement is refined by, and what is in a catalog. */
	static List<AbstractRequirement> parts(AbstractRequirement requirement) {
		return switch (requirement) {
			case Requirement r -> r.getRequirements();
			case RequirementCatalog c -> c.getRequirements();
			case null, default -> List.of();
		};
	}

	// --- Verification --------------------------------------------------------------------------

	public static Boolean getVerdict(Verifiable verifiable) {
		List<AcceptanceCriterion> criteria = criteria(verifiable);
		if (criteria.isEmpty()) {
			return last(verifiable, null);
		}
		boolean all = true;
		for (AcceptanceCriterion criterion: criteria) {
			Boolean passed = last(verifiable, criterion);
			if (Boolean.FALSE.equals(passed)) {
				return false;
			}
			all &= passed != null;
		}
		return all ? true : null;
	}

	/**
	 * What the last verification of a criterion says, or that of the whole, if that is later. The
	 * order is that of the dates, then that of the list. One without a date is before all others,
	 * and one that did not tell is left out.
	 */
	private static Boolean last(Verifiable verifiable, AcceptanceCriterion criterion) {
		Verification last = null;
		for (Verification verification: verifiable.getVerifications()) {
			if (verification.getPassed() == null || !verification.getCriteria().isEmpty() && !verification.getCriteria().contains(criterion)) {
				continue;
			}
			if (last == null || last.getDate() == null || verification.getDate() != null && !verification.getDate().isBefore(last.getDate())) {
				last = verification;
			}
		}
		return last == null ? null : last.getPassed();
	}

	/** The criteria of a requirement, of the one that a reference leads to, or of the one that is claimed to be satisfied. */
	private static List<AcceptanceCriterion> criteria(Verifiable verifiable) {
		EObject target = verifiable instanceof Satisfaction satisfaction ? satisfaction.getTarget() : verifiable;
		return target instanceof AbstractRequirement element && resolve(element) instanceof Requirement requirement
				? new ArrayList<>(requirement.getAcceptanceCriteria())
				: List.of();
	}

}
