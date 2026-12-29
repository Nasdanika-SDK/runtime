package org.nasdanika.sdk.runtime.models.core.util;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.emf.common.notify.Notifier;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability;
import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider;
import org.nasdanika.sdk.runtime.models.core.capability.Capability;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderGroup;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderReference;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityReference;
import org.nasdanika.sdk.runtime.models.core.capability.Provision;
import org.nasdanika.sdk.runtime.models.core.enterprise.Influence;
import org.nasdanika.sdk.runtime.models.core.enterprise.PainPoint;
import org.nasdanika.sdk.runtime.models.core.related.Related;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;
import org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement;
import org.nasdanika.sdk.runtime.models.core.requirement.Derivation;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementReference;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;

/**
 * From concerns of stakeholders to what satisfies them, and back: over requirements that come from
 * the concerns, capabilities that satisfy either, and providers of the capabilities.
 *
 * <p>Relationships are kept with their source, so the way back needs a look at everything that can
 * be a source. That is done once, when this object is created, over a resource set, a resource or
 * an object, with everything they contain, also what is kept in files of its own. A claim in a file
 * that is outside of it is not seen, and neither is what is changed later.
 */
public final class Traceability {

	private final List<EObject> elements = new ArrayList<>();

	/** Claims by what they are about, as it is named there: it can be a reference. */
	private final Map<EObject, List<Satisfaction>> satisfactions = new IdentityHashMap<>();

	private final Map<EObject, List<Derivation>> derivations = new IdentityHashMap<>();

	/** References to requirements, capabilities and providers, by what they lead to in the end. */
	private final Map<EObject, List<EObject>> references = new IdentityHashMap<>();

	public Traceability(Notifier scope) {
		// Over a collection, the tree iterator walks resource sets, resources and objects, the object included
		Set<EObject> seen = Collections.newSetFromMap(new IdentityHashMap<>());
		for (Iterator<?> i = EcoreUtil.getAllContents(Collections.singleton(scope), true); i.hasNext();) {
			if (i.next() instanceof EObject element && !element.eIsProxy() && seen.add(element)) {
				elements.add(element);
				if (element instanceof Satisfaction satisfaction && satisfaction.getTarget() != null) {
					satisfactions.computeIfAbsent(satisfaction.getTarget(), key -> new ArrayList<>()).add(satisfaction);
				} else if (element instanceof Derivation derivation && derivation.getTarget() != null) {
					derivations.computeIfAbsent(resolve(derivation.getTarget()), key -> new ArrayList<>()).add(derivation);
				}
				EObject resolved = resolve(element);
				if (resolved != null && resolved != element) {
					references.computeIfAbsent(resolved, key -> new ArrayList<>()).add(element);
				}
			}
		}
	}

	/** What a reference leads to, null if that is nowhere, and anything else as it is. */
	private static EObject resolve(EObject element) {
		return switch (element) {
			case RequirementReference reference -> RequirementSupport.resolve(reference);
			case CapabilityReference reference -> CapabilitySupport.resolve(reference);
			case CapabilityProviderReference reference -> {
				EObject ret = reference;
				Set<EObject> seen = new HashSet<>();
				while (ret instanceof CapabilityProviderReference r && seen.add(ret)) {
					ret = r.getTarget();
				}
				yield ret instanceof CapabilityProviderReference ? null : ret;
			}
			case null, default -> element;
		};
	}

	private List<EObject> references(EObject element) {
		return references.getOrDefault(element, List.of());
	}

	// --- One step ------------------------------------------------------------------------------

	/**
	 * Who claims to satisfy something: a requirement, a concern, or a capability, where the claims
	 * are provisions. Claims about a reference to it count, and so do those about a requirement or a
	 * catalog that contains it, since they are about everything in it.
	 *
	 * <p>A reference to a requirement is the requirement as it is on one element. For a reference,
	 * the claims are those about it, and those about the requirement itself that are made by this
	 * element or by something it contains. What others claim is about others.
	 */
	public List<Satisfaction> getSatisfactions(EObject target) {
		Set<Satisfaction> ret = new LinkedHashSet<>(satisfactions.getOrDefault(target, List.of()));
		if (target instanceof RequirementReference reference) {
			AbstractRequirement resolved = RequirementSupport.resolve(reference);
			if (resolved != null) {
				for (Satisfaction satisfaction: getSatisfactions(resolved)) {
					if (reference.getSubject() != null && EcoreUtil.isAncestor(reference.getSubject(), satisfaction)) {
						ret.add(satisfaction);
					}
				}
			}
			return List.copyOf(ret);
		}
		for (EObject reference: references(target)) {
			ret.addAll(satisfactions.getOrDefault(reference, List.of()));
		}
		if (target instanceof AbstractRequirement requirement) {
			EObject whole = requirement.getCatalog() == null ? requirement.getSubject() : requirement.getCatalog();
			if (whole instanceof AbstractRequirement) {
				ret.addAll(getSatisfactions(whole));
			}
		}
		return List.copyOf(ret);
	}

	/** What comes from something, by derivations: the requirements that a concern has led to. */
	public List<EObject> getDerived(EObject origin) {
		Set<EObject> ret = new LinkedHashSet<>();
		for (Derivation derivation: derivations.getOrDefault(origin, List.of())) {
			ret.add(derivation.getSource());
		}
		return List.copyOf(ret);
	}

	/**
	 * Who provides a capability: the providers that are kept with it, and the elements that say so by
	 * a provision, whether it is partial or not.
	 */
	public List<EObject> getProviders(Capability capability) {
		Set<EObject> ret = new LinkedHashSet<>();
		collect(capability.getProviders(), ret, new HashSet<>());
		for (Satisfaction satisfaction: getSatisfactions(capability)) {
			if (satisfaction instanceof Provision) {
				ret.add(satisfaction.getSource());
			}
		}
		return List.copyOf(ret);
	}

	private static void collect(List<AbstractCapabilityProvider> providers, Set<EObject> accumulator, Set<EObject> groups) {
		for (AbstractCapabilityProvider element: providers) {
			EObject resolved = resolve(element);
			if (resolved instanceof CapabilityProviderGroup group) {
				if (groups.add(group)) {
					collect(group.getProviders(), accumulator, groups);
				}
			} else if (resolved != null) {
				accumulator.add(resolved);
			}
		}
	}

	// --- All the way ---------------------------------------------------------------------------

	/**
	 * Whether a concern, a requirement, a catalog of them or a capability is satisfied: somebody
	 * claims it, or it has parts, or requirements that come from it, and all of these are satisfied.
	 *
	 * <p>What was checked is worth more than what is claimed: a requirement with a verdict is as the
	 * verdict says. A claim that is partial is not enough, and neither is one that has failed its
	 * verification. What a capability claims counts if somebody provides the capability. That
	 * nobody has verified a claim does not make it false, and its verdict tells.
	 */
	public boolean isSatisfied(EObject target) {
		return isSatisfied(target, null, new HashSet<>());
	}

	/**
	 * @param subject The element that has taken on a requirement by a reference, null if none has. Of
	 * what is shared with other elements, only what is claimed, derived and checked there counts
	 */
	private boolean isSatisfied(EObject target, EObject subject, Set<EObject> path) {
		if (target == null || !path.add(target)) {
			return false; // It would be satisfied by itself
		}
		try {
			boolean shared = subject != null && !EcoreUtil.isAncestor(subject, target);
			if (!shared && target instanceof AbstractRequirement requirement && requirement.getVerdict() != null) {
				return requirement.getVerdict();
			}
			if (target instanceof Capability capability && hasProvider(capability)) {
				return true;
			}
			for (Satisfaction satisfaction: getSatisfactions(target)) {
				if (!satisfaction.isPartial() && !Boolean.FALSE.equals(satisfaction.getVerdict())
						&& (!shared || EcoreUtil.isAncestor(subject, satisfaction))
						&& (!(satisfaction.getSource() instanceof Capability capability) || isSatisfied(capability, null, path))) {
					return true;
				}
			}
			if (target instanceof RequirementReference reference) {
				return isSatisfied(RequirementSupport.resolve(reference), reference.getSubject() == null ? subject : reference.getSubject(), path);
			}
			List<EObject> parts = new ArrayList<>();
			if (target instanceof AbstractRequirement requirement) {
				parts.addAll(RequirementSupport.parts(requirement));
			} else if (target instanceof Capability capability) {
				for (AbstractCapability part: capability.getCapabilities()) {
					parts.add(CapabilitySupport.resolve(part));
				}
			}
			for (EObject derived: getDerived(target)) {
				if (derived instanceof AbstractRequirement && (!shared || EcoreUtil.isAncestor(subject, derived))) {
					parts.add(derived); // And not a criterion, which nobody satisfies
				}
			}
			return !parts.isEmpty() && parts.stream().allMatch(part -> isSatisfied(part, subject, path));
		} finally {
			path.remove(target);
		}
	}

	private static boolean hasProvider(Capability capability) {
		Set<EObject> providers = new HashSet<>();
		collect(capability.getProviders(), providers, new HashSet<>());
		return !providers.isEmpty();
	}

	/** The elements of a type, such as {@code Concern}, that are not satisfied. */
	public <T extends EObject> List<T> getUnsatisfied(Class<T> type) {
		return elements.stream().filter(type::isInstance).map(type::cast).filter(element -> !isSatisfied(element)).toList();
	}

	/**
	 * What an element is for: everything that its claims lead to, over any number of steps. From a
	 * provider to its capabilities, from a capability to those it is a part of and to what it
	 * satisfies, from a requirement to what it comes from, and from a concern to the concerns that it
	 * helps. To remove a pain point is to help what it hinders.
	 *
	 * <p>Two solutions can be compared by it: the concerns that both are for, and those that only one
	 * of them is for. Claims count whether they are partial or not.
	 */
	public Set<EObject> getPurposes(EObject element) {
		Set<EObject> ret = new LinkedHashSet<>();
		Deque<EObject> queue = new ArrayDeque<>(List.of(element));
		while (!queue.isEmpty()) {
			for (EObject next: next(queue.remove())) {
				EObject resolved = resolve(next);
				if (resolved != null && resolved != element && ret.add(resolved)) {
					queue.add(resolved);
				}
			}
		}
		return ret;
	}

	/** What an element is for that is of a type, such as {@code Concern}. */
	public <T extends EObject> List<T> getPurposes(EObject element, Class<T> type) {
		return getPurposes(element).stream().filter(type::isInstance).map(type::cast).toList();
	}

	private List<EObject> next(EObject element) {
		List<EObject> ret = new ArrayList<>();
		if (element instanceof Related related) {
			for (Relationship relationship: related.getRelationships()) {
				if (relationship instanceof Satisfaction || relationship instanceof Derivation
						|| relationship instanceof Influence influence && influence.isHinders() == element instanceof PainPoint) {
					ret.add(relationship.getTarget());
				}
			}
		}
		if (element instanceof AbstractRequirement requirement && requirement.getSubject() instanceof AbstractRequirement whole) {
			ret.add(whole);
		}
		if (element instanceof Capability capability && capability.getCatalog() instanceof Capability whole) {
			ret.add(whole);
		}
		if (element instanceof AbstractCapabilityProvider provider) {
			ret.add(provides(provider));
		}
		for (EObject reference: references(element)) {
			if (reference instanceof AbstractCapabilityProvider provider) {
				ret.add(provides(provider));
			}
		}
		return ret;
	}

	/** The capability of a provider, by itself or by a group that a reference puts there. */
	private EObject provides(AbstractCapabilityProvider provider) {
		Capability ret = CapabilitySupport.getCapability(provider);
		EObject holder = provider.getCatalog();
		while (ret == null && holder instanceof CapabilityProviderGroup group) {
			for (EObject reference: references(group)) {
				if (reference instanceof AbstractCapabilityProvider p && CapabilitySupport.getCapability(p) != null) {
					ret = CapabilitySupport.getCapability(p);
				}
			}
			holder = group.getCatalog();
		}
		return ret;
	}

}
