package org.nasdanika.sdk.runtime.models.core.util;

import java.util.List;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EReference;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.flow.FlowPackage;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;

/**
 * The keys that the Xcore files of this module declare with {@code keys ^id}, and that Xcore leaves
 * out of the generated packages, without an error, because the key attribute is in another package:
 * {@code id} is declared by base's {@code StringIdentity}. Seen with Xcore 1.38, and with 1.39 on
 * EMF codegen 2.48 and Xtext 2.45. A key declared in the package
 * of the reference, as in the telemetry model, is generated. Reading a keyed fragment, such as
 * {@code @accounts[id='checking']}, works without keys; writing one needs them.
 *
 * <p>This bridge adds {@code id} to the references listed here, once, when the package providers
 * register the packages and when {@link KeySupport} or {@link AccountingSupport} is first used. A
 * reference that has keys already is left alone, so the bridge does nothing once Xcore generates
 * them, and can then be deleted. The list must follow the Xcore files, and a test checks it.
 *
 * <p>Reported as <a href="https://github.com/eclipse-emf/org.eclipse.emf/issues/127">EMF issue
 * 127</a> and fixed for Xcore 1.40: the references are linked after the used GenPackages are known.
 * After upgrading, check that the generated package classes add the keys, then delete this class and
 * its calls. KeyTests keeps checking the keys.
 */
final class CoreKeys {

	private static boolean installed;

	private CoreKeys() {
	}

	static synchronized void install() {
		if (installed) {
			return;
		}
		installed = true;
		EAttribute id = BasePackage.Literals.STRING_IDENTITY__ID;
		for (EReference reference : List.of(
				AccountingPackage.Literals.LEDGER__ENTRY_LIFECYCLES,
				AccountingPackage.Literals.LEDGER__ACTORS,
				AccountingPackage.Literals.COMMODITY_CATALOG__COMMODITIES,
				AccountingPackage.Literals.COMMODITY__CONVERSIONS,
				AccountingPackage.Literals.ACCOUNT_CATALOG__ACCOUNTS,
				AccountingPackage.Literals.SOURCE_CATALOG__SOURCES,
				AccountingPackage.Literals.ENTRY_CONTAINER__ENTRIES,
				LifecyclePackage.Literals.LIFECYCLE__STAGES,
				LifecyclePackage.Literals.LIFECYCLE__TRANSITIONS,
				LifecyclePackage.Literals.STAGE__CHILDREN,
				OccupancyPackage.Literals.DIMENSION__POSITIONS,
				OccupancyPackage.Literals.DIMENSION_CATALOG__DIMENSIONS,
				KindPackage.Literals.KINDED__KINDS,
				KindPackage.Literals.KIND_CATALOG__KINDS,
				KindPackage.Literals.KIND_CATALOG__CATALOGS,
				RolePackage.Literals.ROLE_ASSIGNMENT__ACTORS,
				RolePackage.Literals.ACTOR_DOMAIN__ACTORS,
				FlowPackage.Literals.PORT__PARTS,
				FlowPackage.Literals.ACTIVITY__INPUTS,
				FlowPackage.Literals.ACTIVITY__OUTPUTS,
				FlowPackage.Literals.ACTIVITY__ERRORS,
				FlowPackage.Literals.ACTIVITY_CATALOG__ACTIVITIES,
				FlowPackage.Literals.ACTIVITY_CATALOG__ACTORS,
				WorkPackage.Literals.WORKABLE__WORK)) {
			if (reference.getEKeys().isEmpty()) {
				reference.getEKeys().add(id);
			}
		}
	}

}
