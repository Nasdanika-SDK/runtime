package org.example.flow;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.flow.Bindings;
import org.nasdanika.sdk.runtime.common.flow.Flows;
import org.nasdanika.sdk.runtime.common.flow.ListBinding;
import org.nasdanika.sdk.runtime.common.flow.Pump;
import org.nasdanika.sdk.runtime.common.flow.ReactiveList.ListChange;
import org.nasdanika.sdk.runtime.common.flow.ScalarBinding;
import org.nasdanika.sdk.runtime.common.flow.ValueBinding;

class TestBindings {

	@Test
	void aBindingIsAValueNowAndThenEachChange() {
		// tag::binding[]
		Pump pump = new Pump();
		ValueBinding<Integer> quantity = Bindings.value(2, pump); // <1>
		ValueBinding<Integer> price = Bindings.value(5, pump);
		ScalarBinding<Integer> total = Bindings.combine(quantity, price, (q, p) -> q * p);
		assertThat(total.get()).isEqualTo(10); // <2>

		List<Integer> seen = new ArrayList<>();
		Flows.forEach(total, seen::add); // <3>
		quantity.set(3);
		price.set(10);
		pump.settle(); // <4>

		assertThat(seen).containsExactly(10, 30);
		// end::binding[]
	}

	@Test
	void aListBindingSaysWhatChanged() {
		// tag::list[]
		ListBinding<String> chat = Bindings.listOf(List.of("Hello"));
		List<List<ListChange<String>>> batches = new ArrayList<>();
		Flows.forEach(chat, batches::add);

		chat.get().add("How can I help?"); // <1>

		assertThat(batches).containsExactly(
				List.of(new ListChange.Clear<>(), new ListChange.Add<>(0, "Hello")), // <2>
				List.of(new ListChange.Add<>(1, "How can I help?")));
		// end::list[]
	}

}
