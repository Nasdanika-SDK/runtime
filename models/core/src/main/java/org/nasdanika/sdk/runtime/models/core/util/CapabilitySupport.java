package org.nasdanika.sdk.runtime.models.core.util;

import java.util.HashSet;
import java.util.Set;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability;
import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider;
import org.nasdanika.sdk.runtime.models.core.capability.Capability;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityDependency;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityFactory;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityReference;
import org.nasdanika.sdk.runtime.models.core.capability.DependencyKind;
import org.nasdanika.sdk.runtime.models.core.capability.Provision;
import org.nasdanika.sdk.runtime.models.core.related.Related;

/**
 * Operations of the capability model. Who provides a capability, and whom a provider is for, takes
 * more than one element to find out, and is in {@link Traceability}.
 */
public final class CapabilitySupport {

	private CapabilitySupport() {
	}

	/** The capability or the group that an element of a list of capabilities stands for. Null if a reference leads nowhere. */
	public static AbstractCapability resolve(AbstractCapability capability) {
		AbstractCapability ret = capability;
		Set<AbstractCapability> seen = new HashSet<>();
		while (ret instanceof CapabilityReference reference) {
			if (!seen.add(ret)) {
				return null; // References in a circle
			}
			ret = reference.getTarget();
		}
		return ret;
	}

	public static EList<CapabilityDependency> getDependencies(Capability capability) {
		return RequirementSupport.relationships(capability, CapabilityDependency.class);
	}

	/** The capability that a provider is kept with, directly or in groups, and so provides. Null if there is none. */
	public static Capability getCapability(AbstractCapabilityProvider provider) {
		EObject holder = provider.getCatalog();
		while (holder instanceof AbstractCapabilityProvider group) {
			holder = group.getCatalog();
		}
		return holder instanceof Capability capability ? capability : null;
	}

	/** Says that an element provides a capability. */
	public static Provision provide(Related source, AbstractCapability capability) {
		Provision ret = CapabilityFactory.eINSTANCE.createProvision();
		ret.setTarget(capability);
		source.getRelationships().add(ret);
		return ret;
	}

	/** Says that a capability or a provider depends on a capability. */
	public static CapabilityDependency depend(Related source, AbstractCapability capability, DependencyKind kind) {
		CapabilityDependency ret = CapabilityFactory.eINSTANCE.createCapabilityDependency();
		ret.setTarget(capability);
		ret.setKind(kind);
		source.getRelationships().add(ret);
		return ret;
	}

}
