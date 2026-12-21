package org.nasdanika.sdk.runtime.models.core.book;

import java.nio.file.Path;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.example.policy.Policy;
import org.example.policy.PolicyFactory;
import org.example.policy.Rule;

/**
 * The policy that every chapter of the book works on, and what the listings need to save and load it.
 */
final class Retention {

	private Retention() {
		// Static helpers
	}

	// tag::policy[]
	static Policy policy() {
		Policy policy = PolicyFactory.eINSTANCE.createPolicy();
		policy.setId("records-retention");
		policy.setName("Records retention"); // <1>
		policy.setDocumentation( // <2>
				"How long we keep what we write down, and when we **delete** it.");
		policy.setReviewMonths(24); // <3>
		policy.getRules().add(rule("invoices", "Keep invoices for seven years", "P7Y"));
		policy.getRules().add(rule("applications", "Delete job applications after a year", "P1Y"));
		return policy;
	}

	static Rule rule(String id, String name, String retention) {
		Rule rule = PolicyFactory.eINSTANCE.createRule();
		rule.setId(id);
		rule.setName(name);
		rule.setRetention(retention);
		return rule;
	}
	// end::policy[]

	// tag::resource-set[]
	static ResourceSet resourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap()
				.put("xmi", new XMIResourceFactoryImpl());
		return resourceSet;
	}
	// end::resource-set[]

	static URI uri(Path directory, String name) {
		return URI.createFileURI(directory.resolve(name).toString());
	}

}
