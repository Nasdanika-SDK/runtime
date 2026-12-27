package org.nasdanika.sdk.runtime.tests.work;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.WorkReference;

/**
 * The demo project: a plan that is consistent but for what is off on purpose, and a RACI matrix that
 * says who answers for each work item.
 */
class DemoProjectTests {

	static Work project;
	static WorkVolume volume;

	@BeforeAll
	static void generate() {
		project = DemoProject.generate();
		volume = new WorkVolume(project);
	}

	static Work work(String path) {
		return (Work) volume.content(path);
	}

	/** The project and all the work in it. */
	static List<Work> all() {
		List<Work> ret = new ArrayList<>();
		ret.add(project);
		project.getAllWork().forEach(work -> ret.add((Work) work));
		return ret;
	}

	@Test
	void thePhasesAreThoseOfTheMethodAndTheDelivery() {
		assertThat(project.getWork()).extracting(work -> work.getName()).containsExactly("Preliminary", "A. Architecture vision",
				"B. Business architecture", "C. Data architecture", "C. Application architecture", "D. Technology architecture",
				"E. Opportunities and solutions", "Delivery");
		assertThat(project.getStart()).isEqualTo(LocalDate.parse("2026-09-07"));
		assertThat(project.getEnd()).isEqualTo(LocalDate.parse("2027-04-02"));
	}

	@Test
	void oneActorIsAccountableForEachWorkItemAndSomebodyIsResponsible() {
		assertThat(all()).hasSizeGreaterThan(40).allSatisfy(work -> {
			assertThat(WorkSupport.actors(work, "Accountable", DemoProject.AS_OF)).as(work.getName()).hasSize(1);
			assertThat(WorkSupport.actors(work, "Responsible", DemoProject.AS_OF)).as(work.getName()).isNotEmpty();
		});
	}

	@Test
	void eachWorkPackageIsHandedToATeam() {
		ActorDomain teams = (ActorDomain) volume.content("Actors/Delivery teams");
		assertThat(work("8 Delivery").getWork()).hasSize(4).allSatisfy(workPackage ->
			assertThat(teams.getActors()).containsAll(WorkSupport.actors((Work) workPackage, "Responsible", DemoProject.AS_OF)));
	}

	@Test
	void stagesFollowTheDates() {
		assertThat(all()).allSatisfy(work -> {
			assertThat(work.getStage()).as(work.getName()).isNotNull();
			switch (work.getStage().getName()) {
				case "Done" -> assertThat(work.getEnd()).as(work.getName()).isBeforeOrEqualTo(DemoProject.AS_OF);
				case "Planned" -> assertThat(work.getStart() == null || work.getStart().isAfter(DemoProject.AS_OF)).as(work.getName()).isTrue();
				default -> assertThat(work.getStart()).as(work.getName()).isBeforeOrEqualTo(DemoProject.AS_OF);
			}
			// Work is done when all of its parts are
			boolean partsDone = work.getWork().stream().allMatch(part -> "Done".equals(WorkSupport.resolve(part).getStage().getName()));
			if (!work.getWork().isEmpty()) {
				assertThat("Done".equals(work.getStage().getName())).as(work.getName()).isEqualTo(partsDone);
			}
		});
	}

	/** The handover slipped, and one work package still starts before it. */
	@Test
	void onlyTheClaimsHistoryIsInConflict() {
		Work history = work("8 Delivery/8.3 Claims history");
		assertThat(WorkSupport.conflicts(project)).extracting(Dependency::getSource).containsExactly(history);
		Work handover = work("7 E. Opportunities and solutions/7.4 Handover to the delivery teams");
		assertThat(handover.getOccupancies()).hasSize(2); // The first plan is the baseline

		// By the plan of December it would have worked
		Dependency conflict = WorkSupport.conflicts(project).getFirst();
		assertThat(conflict.getPredecessor()).isSameAs(handover);
		String planned = handover.getOccupancies().getFirst().getExtents().getFirst().getEnd().getValue();
		assertThat(history.getStart()).isAfter(LocalDate.parse(planned));
	}

	/** The handover was to be before the end of the year. The project still ends before its own deadline. */
	@Test
	void onlyTheHandoverMissesItsDeadline() {
		Work handover = work("7 E. Opportunities and solutions/7.4 Handover to the delivery teams");
		assertThat(WorkSupport.late(project)).containsExactly(handover);
		assertThat(project.getDeadline()).isAfter(project.getEnd());

		// By the plan of December it would have been in time
		String planned = handover.getOccupancies().getFirst().getExtents().getFirst().getEnd().getValue();
		assertThat(handover.getDeadline()).isAfter(LocalDate.parse(planned));
	}

	@Test
	void whatItTakesRollsUp() {
		Commodity architects = commodity("ARCHITECT-HOUR");
		Work phase = work("3 B. Business architecture");
		assertThat(phase.balance(DemoProject.ESTIMATE, architects, null)).isEqualByComparingTo("112"); // 40 + 40 + 32
		assertThat(phase.balance(DemoProject.ACTUAL, architects, null)).isEqualByComparingTo("111"); // 46 + 38 + 27

		BigDecimal parts = BigDecimal.ZERO;
		for (var part : project.getWork()) {
			parts = parts.add(dollars((Work) part, DemoProject.ESTIMATE));
		}
		assertThat(dollars(project, DemoProject.ESTIMATE)).isEqualByComparingTo(parts).isGreaterThan(new BigDecimal("100000"));

		// It started early, and is over its estimate with a task to go
		Work identity = work("8 Delivery/8.1 Customer identity");
		assertThat(dollars(identity, DemoProject.ACTUAL)).isGreaterThan(dollars(identity, DemoProject.ESTIMATE));
	}

	/** A release refers to work and does not contain it, so that nothing is counted twice. */
	@Test
	void theReleasesAreASecondBreakdownOfTheSameWork() {
		String release = "7 E. Opportunities and solutions/7.3 Transition architectures/7.3.1 Release 1: follow a claim";
		assertThat(work(release).getWork()).hasSize(4).allSatisfy(part -> assertThat(part).isInstanceOf(WorkReference.class));
		assertThat(dollars(work(release), DemoProject.ESTIMATE)).isZero();
	}

	@Test
	void linksOfReleasesLeadToTheWork() throws Exception {
		String release = "7 E. Opportunities and solutions/7.3 Transition architectures/7.3.1 Release 1: follow a claim/";
		assertThat(volume.readLink(release + "7.3.1.2 Status of a claim")).isEqualTo("8 Delivery/8.2 Claims service/8.2.1 Status of a claim");
	}

	@Test
	void everyElementHasAnId() {
		assertThat(KeySupport.check(project)).isEmpty();
	}

	static BigDecimal dollars(Work work, String account) {
		return AccountingSupport.value(work, account, project.getCurrency(), DemoProject.AS_OF);
	}

	static Commodity commodity(String code) {
		return (Commodity) project.getCommodities().stream().filter(c -> c instanceof Commodity commodity && code.equals(commodity.getCode())).findFirst().orElseThrow();
	}

}
