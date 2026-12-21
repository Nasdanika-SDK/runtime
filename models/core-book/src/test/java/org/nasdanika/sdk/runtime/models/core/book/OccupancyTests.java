package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;

import org.example.policy.Policy;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.occupancy.Coordinate;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.Extent;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.occupancy.Position;
import org.nasdanika.sdk.runtime.models.core.occupancy.Transition;

class OccupancyTests {

	// tag::extents[]
	/** From a date up to another date, or from a date on. */
	static Extent period(Dimension time, String start, String end) {
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		extent.setDimension(time);
		extent.setStart(coordinate(time, start));
		if (end != null) {
			extent.setEnd(coordinate(time, end));
			extent.setEndExclusive(true); // <1>
		}
		return extent;
	}

	private static Coordinate coordinate(Dimension time, String date) {
		Coordinate coordinate = OccupancyFactory.eINSTANCE.createCoordinate();
		coordinate.setDimension(time);
		coordinate.setValue(date); // <2>
		return coordinate;
	}

	/** At a named position, and nowhere else. */
	static Extent at(Dimension dimension, Position position) {
		Extent extent = OccupancyFactory.eINSTANCE.createExtent();
		extent.setDimension(dimension);
		Coordinate start = OccupancyFactory.eINSTANCE.createCoordinate();
		start.setPosition(position); // <3>
		Coordinate end = OccupancyFactory.eINSTANCE.createCoordinate();
		end.setPosition(position);
		extent.setStart(start);
		extent.setEnd(end);
		return extent;
	}
	// end::extents[]

	static Dimension time() {
		Dimension time = OccupancyFactory.eINSTANCE.createDimension();
		time.setName("Calendar time");
		time.setComparator("iso8601");
		return time;
	}

	static Occupancy occupancy(Extent... extents) {
		Occupancy occupancy = OccupancyFactory.eINSTANCE.createOccupancy();
		occupancy.getExtents().addAll(java.util.List.of(extents));
		return occupancy;
	}

	@Test
	void aPolicyIsInForceSomewhereForSomeTime() {
		// tag::occupancy[]
		Dimension time = time();
		Dimension jurisdiction = OccupancyFactory.eINSTANCE.createDimension();
		jurisdiction.setName("Jurisdiction");
		Position canada = OccupancyFactory.eINSTANCE.createPosition();
		canada.setName("Canada");
		jurisdiction.getPositions().add(canada);

		Occupancy pilot = occupancy( // <1>
				period(time, "2027-01-01", "2027-07-01"),
				at(jurisdiction, canada));
		Occupancy everywhere = occupancy(period(time, "2027-07-01", null)); // <2>
		everywhere.getPredecessors().add(pilot);

		Policy policy = Retention.policy();
		policy.getOccupancies().add(pilot);
		policy.getOccupancies().add(everywhere);

		Transition rollout = OccupancyFactory.eINSTANCE.createTransition(); // <3>
		rollout.setName("rollout");
		rollout.setTarget(everywhere);
		pilot.getRelationships().add(rollout);
		// end::occupancy[]

		assertThat(everywhere.getSubject()).isSameAs(policy);
		assertThat(everywhere.getExtents()).singleElement().extracting(Extent::getEnd).isNull();
		assertThat(rollout.getSource()).isSameAs(pilot);
	}

}
