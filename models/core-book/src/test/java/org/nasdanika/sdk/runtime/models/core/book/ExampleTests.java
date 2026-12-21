package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;

import org.example.policy.Policy;
import org.example.policy.Rule;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.example.Example;
import org.nasdanika.sdk.runtime.models.core.example.ExampleFactory;
import org.nasdanika.sdk.runtime.models.core.example.Payload;

class ExampleTests {

	static Payload payload(String text) {
		Payload payload = ExampleFactory.eINSTANCE.createPayload();
		payload.setText(text);
		payload.setFormat("json");
		return payload;
	}

	@Test
	void aRuleHasExamples() {
		// tag::example[]
		Policy policy = Retention.policy();
		Rule applications = policy.getRules().get(1);

		Example hired = ExampleFactory.eINSTANCE.createExample();
		hired.setName("The applicant was hired");
		hired.setInput(payload("{ \"received\": \"2026-03-02\", \"hired\": true }")); // <1>
		hired.setOutput(payload("{ \"delete\": null }"));
		hired.setRationale("The application is now a part of the file of an employee."); // <2>
		applications.getExamples().add(hired);

		Example tooSoon = ExampleFactory.eINSTANCE.createExample();
		tooSoon.setName("Deleted on the day of the decision");
		tooSoon.setInput(payload("{ \"received\": \"2026-03-02\", \"hired\": false }"));
		tooSoon.setOutput(payload("{ \"delete\": \"2026-03-20\" }"));
		tooSoon.setNegative(true); // <3>
		applications.getExamples().add(tooSoon);
		// end::example[]
		assertThat(applications.getExamples()).hasSize(2);
	}

}
