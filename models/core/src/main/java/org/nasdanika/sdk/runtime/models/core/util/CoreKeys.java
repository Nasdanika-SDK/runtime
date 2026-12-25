package org.nasdanika.sdk.runtime.models.core.util;

import java.util.List;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EReference;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;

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
				RolePackage.Literals.ACTOR_DOMAIN__ACTORS)) {
			if (reference.getEKeys().isEmpty()) {
				reference.getEKeys().add(id);
			}
		}
	}

}
