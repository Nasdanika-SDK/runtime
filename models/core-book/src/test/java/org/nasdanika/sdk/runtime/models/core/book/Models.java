package org.nasdanika.sdk.runtime.models.core.book;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.ecore.EPackage;
import org.example.policy.PolicyPackage;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.change.ChangePackage;
import org.nasdanika.sdk.runtime.models.core.chart.ChartPackage;
import org.nasdanika.sdk.runtime.models.core.document.DocumentPackage;
import org.nasdanika.sdk.runtime.models.core.enterprise.EnterprisePackage;
import org.nasdanika.sdk.runtime.models.core.example.ExamplePackage;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;

/**
 * The models of the book, in the order of its chapters.
 */
final class Models {

	/**
	 * The models of the core module: the thirteen nano-models, the core model on top of them, and the
	 * accounting model, which is built on them too.
	 */
	static final List<EPackage> CORE = List.of(
			BasePackage.eINSTANCE,
			RelatedPackage.eINSTANCE,
			ChangePackage.eINSTANCE,
			OccupancyPackage.eINSTANCE,
			KindPackage.eINSTANCE,
			RolePackage.eINSTANCE,
			IamPackage.eINSTANCE,
			SealPackage.eINSTANCE,
			LifecyclePackage.eINSTANCE,
			EnterprisePackage.eINSTANCE,
			DocumentPackage.eINSTANCE,
			ChartPackage.eINSTANCE,
			ExamplePackage.eINSTANCE,
			CorePackage.eINSTANCE,
			AccountingPackage.eINSTANCE);

	/** With the example model. */
	static final List<EPackage> ALL = all();

	private Models() {
		// Constants
	}

	private static List<EPackage> all() {
		List<EPackage> all = new ArrayList<>(CORE);
		all.add(PolicyPackage.eINSTANCE);
		return List.copyOf(all);
	}

}
