package org.example.flow;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.telemetry.PublishingSpan;
import org.nasdanika.sdk.runtime.common.telemetry.PublishingTracerProvider;
import org.nasdanika.sdk.runtime.common.waypoint.StateWaypoint;
import org.nasdanika.sdk.runtime.common.waypoint.TelemetryWaypoint;
import org.nasdanika.sdk.runtime.common.waypoint.Waypoint;
import org.nasdanika.sdk.runtime.common.waypoint.Waypoints;

import io.opentelemetry.api.trace.TracerProvider;

class TestWaypoints {

	@Test
	void anExecutionIsAGraphOfWaypoints() {
		// tag::lineage[]
		StateWaypoint<String, Integer> order = Waypoints.root("order", 3); // <1>
		StateWaypoint<String, Integer> price = order.commit("price", 3 * 40); // <2>
		StateWaypoint<String, Boolean> stock = order.commit("stock", true);
		StateWaypoint<String, String> ship = price.merge("ship", "charge 120", List.of(stock)); // <3>

		assertThat(ship.lineage().map(Waypoint::getElement))
				.containsExactly("ship", "price", "stock", "order"); // <4>
		assertThat(order.getState()).isEqualTo(3); // <5>
		// end::lineage[]
	}

	@Test
	void theTreeOfWaypointsIsTheTreeOfSpans() {
		// tag::spans[]
		try (var provider = new PublishingTracerProvider(TracerProvider.noop())) {
			TelemetryWaypoint<String> order = Waypoints.traced(
					Waypoints.root("order"),
					provider.get("orders"),
					element -> "step " + element); // <1>
			TelemetryWaypoint<String> validate = order.commit("validate"); // <2>

			PublishingSpan span = (PublishingSpan) validate.getSpan();
			assertThat(span.getName()).isEqualTo("step validate");
			assertThat(span.getParent()).isSameAs(order.getSpan());
			validate.close(); // <3>
			order.close();
		}
		// end::spans[]
	}

}
