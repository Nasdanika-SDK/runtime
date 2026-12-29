import org.eclipse.emf.ecore.EPackage;
import org.nasdanika.sdk.runtime.models.core.util.AccountingEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.AnalysisEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.BaseEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.BindingEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.CapabilityEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.CoreEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.KindEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.ChangeEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.ChartEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.DocumentEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.EnterpriseEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.ExampleEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.FlowEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.IamEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.LifecycleEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.OccupancyEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.RelatedEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.RequirementEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.RoleEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.SealEPackageProvider;
import org.nasdanika.sdk.runtime.models.core.util.WorkEPackageProvider;

module org.nasdanika.sdk.runtime.models.core {
	
	exports org.nasdanika.sdk.runtime.models.core;
	exports org.nasdanika.sdk.runtime.models.core.impl;
	exports org.nasdanika.sdk.runtime.models.core.util;
	
	exports org.nasdanika.sdk.runtime.models.core.base;
	exports org.nasdanika.sdk.runtime.models.core.base.impl;
	exports org.nasdanika.sdk.runtime.models.core.base.util;
	
	exports org.nasdanika.sdk.runtime.models.core.kind;
	exports org.nasdanika.sdk.runtime.models.core.kind.impl;
	exports org.nasdanika.sdk.runtime.models.core.kind.util;
	
	exports org.nasdanika.sdk.runtime.models.core.change;
	exports org.nasdanika.sdk.runtime.models.core.change.impl;
	exports org.nasdanika.sdk.runtime.models.core.change.util;
	
	exports org.nasdanika.sdk.runtime.models.core.chart;
	exports org.nasdanika.sdk.runtime.models.core.chart.impl;
	exports org.nasdanika.sdk.runtime.models.core.chart.util;
	
	exports org.nasdanika.sdk.runtime.models.core.document;
	exports org.nasdanika.sdk.runtime.models.core.document.impl;
	exports org.nasdanika.sdk.runtime.models.core.document.util;
	
	exports org.nasdanika.sdk.runtime.models.core.enterprise;
	exports org.nasdanika.sdk.runtime.models.core.enterprise.impl;
	exports org.nasdanika.sdk.runtime.models.core.enterprise.util;
	
	exports org.nasdanika.sdk.runtime.models.core.example;
	exports org.nasdanika.sdk.runtime.models.core.example.impl;
	exports org.nasdanika.sdk.runtime.models.core.example.util;
	
	exports org.nasdanika.sdk.runtime.models.core.iam;
	exports org.nasdanika.sdk.runtime.models.core.iam.impl;
	exports org.nasdanika.sdk.runtime.models.core.iam.util;
	
	exports org.nasdanika.sdk.runtime.models.core.lifecycle;
	exports org.nasdanika.sdk.runtime.models.core.lifecycle.impl;
	exports org.nasdanika.sdk.runtime.models.core.lifecycle.util;
	
	exports org.nasdanika.sdk.runtime.models.core.occupancy;
	exports org.nasdanika.sdk.runtime.models.core.occupancy.impl;
	exports org.nasdanika.sdk.runtime.models.core.occupancy.util;
	
	exports org.nasdanika.sdk.runtime.models.core.related;
	exports org.nasdanika.sdk.runtime.models.core.related.impl;
	exports org.nasdanika.sdk.runtime.models.core.related.util;
	
	exports org.nasdanika.sdk.runtime.models.core.role;
	exports org.nasdanika.sdk.runtime.models.core.role.impl;
	exports org.nasdanika.sdk.runtime.models.core.role.util;
	
	exports org.nasdanika.sdk.runtime.models.core.seal;
	exports org.nasdanika.sdk.runtime.models.core.seal.impl;
	exports org.nasdanika.sdk.runtime.models.core.seal.util;
	
	exports org.nasdanika.sdk.runtime.models.core.accounting;
	exports org.nasdanika.sdk.runtime.models.core.accounting.impl;
	exports org.nasdanika.sdk.runtime.models.core.accounting.util;
	
	exports org.nasdanika.sdk.runtime.models.core.flow;
	exports org.nasdanika.sdk.runtime.models.core.flow.impl;
	exports org.nasdanika.sdk.runtime.models.core.flow.util;
	
	exports org.nasdanika.sdk.runtime.models.core.work;
	exports org.nasdanika.sdk.runtime.models.core.work.impl;
	exports org.nasdanika.sdk.runtime.models.core.work.util;
	
	exports org.nasdanika.sdk.runtime.models.core.requirement;
	exports org.nasdanika.sdk.runtime.models.core.requirement.impl;
	exports org.nasdanika.sdk.runtime.models.core.requirement.util;
	
	exports org.nasdanika.sdk.runtime.models.core.decision.analysis;
	exports org.nasdanika.sdk.runtime.models.core.decision.analysis.impl;
	exports org.nasdanika.sdk.runtime.models.core.decision.analysis.util;
	
	exports org.nasdanika.sdk.runtime.models.core.decision.binding;
	exports org.nasdanika.sdk.runtime.models.core.decision.binding.impl;
	exports org.nasdanika.sdk.runtime.models.core.decision.binding.util;
	
	exports org.nasdanika.sdk.runtime.models.core.capability;
	exports org.nasdanika.sdk.runtime.models.core.capability.impl;
	exports org.nasdanika.sdk.runtime.models.core.capability.util;
	
	requires transitive org.eclipse.emf.common;
	requires transitive org.eclipse.emf.ecore;
	requires transitive org.eclipse.emf.cdo;
	requires transitive org.eclipse.emf.cdo.common;
	requires transitive org.eclipse.net4j.util;
	requires java.scripting;
	
	provides EPackage with 
		CoreEPackageProvider, 
		BaseEPackageProvider, 
		ChangeEPackageProvider, 
		ChartEPackageProvider, 
		DocumentEPackageProvider, 
		EnterpriseEPackageProvider, 
		ExampleEPackageProvider, 
		IamEPackageProvider, 
		LifecycleEPackageProvider, 
		OccupancyEPackageProvider, 
		RelatedEPackageProvider, 
		RoleEPackageProvider, 
		SealEPackageProvider, 
		AccountingEPackageProvider, 
		WorkEPackageProvider, 
		FlowEPackageProvider, 
		KindEPackageProvider,
		RequirementEPackageProvider,
		AnalysisEPackageProvider,
		BindingEPackageProvider,
		CapabilityEPackageProvider;
	
}