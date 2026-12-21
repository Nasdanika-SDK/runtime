package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.example.policy.Policy;
import org.example.policy.Rule;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.base.BaseFactory;
import org.nasdanika.sdk.runtime.models.core.base.SpelEvaluator;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.Action;
import org.nasdanika.sdk.runtime.models.core.iam.Effect;
import org.nasdanika.sdk.runtime.models.core.iam.EngagedSubject;
import org.nasdanika.sdk.runtime.models.core.iam.Group;
import org.nasdanika.sdk.runtime.models.core.iam.IamFactory;
import org.nasdanika.sdk.runtime.models.core.iam.Principal;
import org.nasdanika.sdk.runtime.models.core.iam.Realm;
import org.nasdanika.sdk.runtime.models.core.iam.Subject;

class IamTests {

	final Realm company = IamFactory.eINSTANCE.createRealm();
	final Principal nadia = principal("nadia");
	final Principal tom = principal("tom");
	final Principal assistant = principal("records-assistant");
	final Group records = IamFactory.eINSTANCE.createGroup();
	final Group staff = IamFactory.eINSTANCE.createGroup();
	final Action edit = action("edit");
	final Action view = action("view");

	static Principal principal(String id) {
		Principal principal = IamFactory.eINSTANCE.createPrincipal();
		principal.setId(id);
		principal.getAliases().add(id + "@example.org");
		return principal;
	}

	static Action action(String id) {
		Action action = IamFactory.eINSTANCE.createAction();
		action.setId(id);
		return action;
	}

	// tag::entry[]
	static AccessControlEntry entry(Effect effect, Action action, Subject... subjects) {
		AccessControlEntry entry = IamFactory.eINSTANCE.createAccessControlEntry();
		entry.setEffect(effect);
		entry.getActions().add(action);
		entry.getSubjects().addAll(List.of(subjects));
		return entry;
	}
	// end::entry[]

	IamTests() {
		// tag::realm[]
		staff.setId("staff");
		records.setId("records");
		records.getMembers().addAll(List.of(nadia, assistant)); // <1>
		staff.getMembers().addAll(List.of(records, tom)); // <2>
		edit.getChildren().add(view); // <3>

		company.setName("Company");
		company.getSubjects().addAll(List.of(nadia, tom, assistant, records, staff));
		company.getActions().add(edit);
		// end::realm[]
	}

	@Test
	void whoMayReadAndWhoMayEdit() {
		// tag::entries[]
		Policy policy = Retention.policy();
		policy.getAccessControl().add(entry(Effect.ALLOW, view, staff));
		policy.getAccessControl().add(entry(Effect.ALLOW, edit, records));
		policy.getAccessControl().add(entry(Effect.DENY, edit, assistant)); // <1>

		Rule applications = policy.getRules().get(1);
		applications.getAccessControl().add(entry(Effect.ALLOW, view, records)); // <2>
		// end::entries[]
		Retention.resourceSet().createResource(URI.createURI("company.xmi")).getContents().addAll(List.of(company, policy));

		assertThat(Access.allowed(nadia, edit, policy)).isTrue();
		assertThat(Access.allowed(nadia, view, policy)).isTrue();
		assertThat(Access.allowed(tom, view, policy)).isTrue();
		assertThat(Access.allowed(tom, edit, policy)).isFalse();
		assertThat(Access.allowed(assistant, view, policy)).isTrue();
		assertThat(Access.allowed(assistant, edit, policy)).isFalse();
		assertThat(Access.allowed(nadia, view, applications)).isTrue();
		assertThat(Access.allowed(tom, view, applications)).isFalse();
	}

	@Test
	void aRuleOfAccessCanBeAboutWhoeverOwnsTheElement() {
		// tag::engaged[]
		EngagedSubject owner = IamFactory.eINSTANCE.createEngagedSubject(); // <1>
		owner.setRole("Owner");
		owner.setInherited(true);
		AccessControlEntry entry = entry(Effect.ALLOW, edit, owner);

		SpelEvaluator draft = BaseFactory.eINSTANCE.createSpelEvaluator(); // <2>
		draft.setExpression("element.sojourns.?[end == null and stage.id == 'draft'].size() > 0");
		entry.setCondition(draft);

		Policy policy = Retention.policy();
		policy.getAccessControl().add(entry);
		// end::engaged[]

		// An entry with a condition is refused by the demonstration, and is not quietly an allow
		assertThatThrownBy(() -> Access.allowed(nadia, edit, policy)).isInstanceOf(UnsupportedOperationException.class);
	}

	@Test
	void documentationCanBeForSomeReaders() {
		// tag::document[]
		var internal = CoreFactory.eINSTANCE.createTextDocument();
		internal.setName("Where the archive is");
		internal.getAccessControl().add(entry(Effect.ALLOW, view, records));
		Policy policy = Retention.policy();
		policy.getDocuments().add(internal);
		// end::document[]
		Retention.resourceSet().createResource(URI.createURI("company.xmi")).getContents().addAll(List.of(company, policy));

		assertThat(Access.allowed(nadia, view, internal)).isTrue();
		assertThat(Access.allowed(tom, view, internal)).isFalse();
		assertThat(internal).isInstanceOf(org.nasdanika.sdk.runtime.models.core.role.Undergoer.class);
	}

}
