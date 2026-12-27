package org.nasdanika.sdk.runtime.models.core.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.role.ActorReference;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RoleAssignment;
import org.nasdanika.sdk.runtime.models.core.role.RoleFactory;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.KeySupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint;
import org.nasdanika.sdk.runtime.models.core.work.WorkFactory;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.WorkReference;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * Work: what it is on, its plan, its dependencies, who does it, and what it takes.
 */
public class WorkTests {

	private static final AccountingFactory ACCOUNTING = AccountingFactory.eINSTANCE;

	private final Dimension calendar = OccupancyFactory.eINSTANCE.createDimension();

	public WorkTests() {
		calendar.setId("calendar");
		calendar.setComparator(AccountingSupport.ISO8601);
	}

	private static Work work(Workable subject, String name) {
		Work work = CoreFactory.eINSTANCE.createWork();
		work.setName(name);
		if (subject != null) {
			subject.getWork().add(work);
		}
		return work;
	}

	private Work work(Workable subject, String name, String start, String end) {
		Work work = work(subject, name);
		WorkSupport.plan(work, calendar, start, end);
		return work;
	}

	private static LocalDate day(String date) {
		return LocalDate.parse(date);
	}

	@Test
	void workIsOnLedgersAccountsAndEntries() {
		assertThat(List.of(AccountingPackage.Literals.LEDGER, AccountingPackage.Literals.ACCOUNT, AccountingPackage.Literals.ENTRY,
				CorePackage.Literals.WORK)).allSatisfy(type -> assertThat(WorkPackage.Literals.WORKABLE.isSuperTypeOf(type)).isTrue());
		assertThat(AccountingPackage.eINSTANCE.getEClassifiers()).filteredOn(EClass.class::isInstance).allSatisfy(type ->
				assertThat(((EClass) type).getEAllStructuralFeatures()).extracting(EStructuralFeature::getName).doesNotHaveDuplicates());

		Transaction transaction = ACCOUNTING.createTransaction();
		Work reconcile = work(transaction, "Reconcile");
		Work ask = work(reconcile, "Ask the bank");
		assertThat(reconcile.getSubject()).isSameAs(transaction);
		assertThat(transaction.getAllWork()).containsExactly(reconcile, ask);
	}

	@Test
	void aPlanRollsUpFromTheParts() {
		Work project = work(null, "Project");
		assertThat(project.getStart()).isNull();
		assertThat(project.getEnd()).isNull();

		Work design = work(project, "Design");
		work(design, "Data", "2026-09-07", "2026-09-18");
		work(design, "Applications", "2026-09-21", "2026-10-02");
		work(project, "Not planned yet");
		assertThat(project.getStart()).isEqualTo(day("2026-09-07"));
		assertThat(project.getEnd()).isEqualTo(day("2026-10-02"));

		// What is said wins over what is computed, each day on its own
		WorkSupport.plan(design, calendar, "2026-09-01", null);
		assertThat(design.getStart()).isEqualTo(day("2026-09-01"));
		assertThat(design.getEnd()).isEqualTo(day("2026-10-02"));

		// A reference is counted where its target is
		WorkReference reference = WorkFactory.eINSTANCE.createWorkReference();
		reference.setTarget(work(null, "Of another team", "2020-01-01", "2030-01-01"));
		project.getWork().add(reference);
		assertThat(project.getEnd()).isEqualTo(day("2026-10-02"));
		assertThat(project.getAllWork()).hasSize(4);
	}

	@Test
	void aPlanThatChangesKeepsTheOldOne() {
		Work design = work(null, "Design", "2026-09-07", "2026-09-07");
		assertThat(design.getStart()).isEqualTo(design.getEnd()); // One day
		WorkSupport.plan(design, calendar, day("2026-09-14"), day("2026-09-25"));
		assertThat(design.getStart()).isEqualTo(day("2026-09-14"));
		assertThat(design.getOccupancies()).hasSize(2);
		assertThat(design.getOccupancies().getLast().getPredecessors()).containsExactly(design.getOccupancies().getFirst());
	}

	/** A plan with relative dates is a template: it moves with the start of the work above. */
	@Test
	void aRelativePlanMovesWithTheWorkAbove() {
		Work project = work(null, "Project", "2026-09-07", null);
		Work phase = work(project, "Phase"); // No start of its own, so the one above it counts
		Work design = work(phase, "Design", "P14D", "P27D");
		assertThat(design.getStart()).isEqualTo(day("2026-09-21"));
		assertThat(project.getEnd()).isEqualTo(day("2026-10-04"));

		WorkSupport.plan(project, calendar, "2026-10-05", null);
		assertThat(design.getStart()).isEqualTo(day("2026-10-19"));

		// With nothing above that has a start there is nothing to be relative to
		assertThat(work(null, "Alone", "P14D", "P27D").getStart()).isNull();
	}

	/** A deadline is not a plan: a new plan does not move it, and work may end before it, on it, or too late. */
	@Test
	void aDeadlineIsApartFromThePlan() {
		Work project = work(null, "Project", "2026-09-07", "2026-10-02");
		Work design = work(project, "Design", "P0D", "P11D");
		assertThat(project.isWithinDeadline()).isTrue(); // None
		project.setDeadline(day("2026-10-02"));
		design.setDeadline(day("2026-09-17"));
		assertThat(project.isWithinDeadline()).isTrue(); // The last day is included
		assertThat(design.isWithinDeadline()).isFalse(); // The 18th
		assertThat(WorkSupport.late(project)).containsExactly(design);

		WorkSupport.plan(project, calendar, "2026-08-31", "2026-10-02");
		assertThat(design.getDeadline()).isEqualTo(day("2026-09-17"));
		assertThat(WorkSupport.late(project)).isEmpty();

		// A part that ends too late, though the project says that it ends in time
		Work test = work(project, "Test", "2026-10-01", "2026-10-09");
		assertThat(project.getEnd()).isEqualTo(day("2026-10-02"));
		assertThat(WorkSupport.late(project)).containsExactly(project);
		assertThat(test.isWithinDeadline()).isTrue(); // It has no deadline of its own

		Work unplanned = work(null, "Not planned");
		unplanned.setDeadline(day("2026-10-02"));
		assertThat(unplanned.isWithinDeadline()).isTrue();
	}

	@Test
	void aDependencyConstrainsThePlan() {
		Work first = work(null, "First", "2026-09-07", "2026-09-11");
		Work second = work(null, "Second", "2026-09-11", "2026-09-16");

		// The day the first one ends is still a day of the first one
		assertThat(satisfied(second, first, TemporalConstraint.FINISH_TO_START, null)).isFalse();
		assertThat(satisfied(second, first, TemporalConstraint.FINISH_TO_START, "-P1D")).isTrue();
		assertThat(satisfied(second, first, TemporalConstraint.START_TO_START, null)).isTrue();
		assertThat(satisfied(second, first, TemporalConstraint.START_TO_START, "P4D")).isTrue();
		assertThat(satisfied(second, first, TemporalConstraint.START_TO_START, "P5D")).isFalse();
		assertThat(satisfied(second, first, TemporalConstraint.FINISH_TO_FINISH, "P5D")).isTrue();
		assertThat(satisfied(second, first, TemporalConstraint.FINISH_TO_FINISH, "P1W")).isFalse();
		assertThat(satisfied(second, first, TemporalConstraint.START_TO_FINISH, "P9D")).isTrue();
		assertThat(satisfied(second, first, TemporalConstraint.START_TO_FINISH, "P10D")).isFalse();

		assertThat(satisfied(second, work(null, "Not planned"), TemporalConstraint.FINISH_TO_START, null)).isTrue();
	}

	private static boolean satisfied(Work work, Work predecessor, TemporalConstraint constraint, String lag) {
		Dependency dependency = WorkSupport.depend(work, predecessor, constraint, lag);
		assertThat(work.getDependencies()).contains(dependency);
		return dependency.isSatisfied();
	}

	@Test
	void conflictsAreFoundAtAnyDepthAndThroughReferences() {
		Work project = work(null, "Project");
		Work design = work(project, "Design", "2026-09-07", "2026-09-18");
		Work build = work(work(project, "Delivery"), "Build", "2026-09-14", "2026-10-02");
		WorkReference reference = WorkFactory.eINSTANCE.createWorkReference();
		reference.setTarget(design);
		Dependency dependency = WorkSupport.depend(build, reference);
		assertThat(dependency.getPredecessor()).isSameAs(design);
		assertThat(WorkSupport.conflicts(project)).containsExactly(dependency);

		WorkSupport.plan(build, calendar, "2026-09-21", "2026-10-02");
		assertThat(WorkSupport.conflicts(project)).isEmpty();
	}

	@Test
	void whoIsAccountableDependsOnTheDate() {
		Work design = work(null, "Design");
		Role accountable = RoleFactory.eINSTANCE.createRole();
		accountable.setName("Accountable");
		design.getRoles().add(accountable);
		Actor nadia = assign(accountable, "nadia", null, day("2026-09-30"));
		Actor tom = assign(accountable, "tom", day("2026-10-01"), null);

		assertThat(WorkSupport.actors(design, "Accountable", day("2026-09-30"))).containsExactly(nadia);
		assertThat(WorkSupport.actors(design, "Accountable", day("2026-10-01"))).containsExactly(tom);
		assertThat(WorkSupport.actors(design, "Accountable", null)).containsExactly(nadia, tom);
		assertThat(WorkSupport.actors(design, "Informed", null)).isEmpty();
	}

	private Actor assign(Role role, String id, LocalDate from, LocalDate to) {
		Actor actor = RoleFactory.eINSTANCE.createActor();
		actor.setId(id);
		ActorReference reference = RoleFactory.eINSTANCE.createActorReference();
		reference.setTarget(actor);
		RoleAssignment assignment = RoleFactory.eINSTANCE.createRoleAssignment();
		assignment.getActors().add(reference);
		AccountingSupport.span(assignment, calendar, from, to);
		role.getAssignments().add(assignment);
		return actor;
	}

	/** Hours are booked where they are spent, and add up: in the parts of work, and in the work on accounts and entries. */
	@Test
	void whatWorkTakesRollsUp() {
		Ledger household = ACCOUNTING.createLedger();
		Commodity hours = ACCOUNTING.createCommodity();
		hours.setCode("HOUR");
		household.getCommodities().add(hours);
		Account assets = account(household, "assets");
		Account checking = account(assets, "checking");
		Statement november = ACCOUNTING.createStatement();
		checking.getEntries().add(november);
		Transaction coffee = ACCOUNTING.createTransaction();
		november.getEntries().add(coffee);

		Work review = work(household, "Review the year");
		book(review, hours, "3");
		book(work(review, "Print"), hours, "0.5");
		book(work(checking, "Order checks"), hours, "0.25");
		Work close = work(november, "Close November");
		book(close, hours, "1");
		book(work(coffee, "Find the receipt"), hours, "0.75");

		assertThat(review.balance("effort", hours, null)).isEqualByComparingTo("3.5");
		assertThat(close.balance("effort", hours, null)).isEqualByComparingTo("1");
		assertThat(household.balance("effort", hours, null)).isEqualByComparingTo("5.5");
		assertThat(household.balance(null, hours, null)).isEqualByComparingTo("5.5");
		// The balance of an account is of its entries, and not of the work on it
		assertThat(checking.balance(hours, null)).isZero();
	}

	private static Account account(AccountCatalog catalog, String id) {
		Account account = ACCOUNTING.createAccount();
		account.setId(id);
		catalog.getAccounts().add(account);
		return account;
	}

	private static void book(Work work, Commodity hours, String amount) {
		Transaction transaction = ACCOUNTING.createTransaction();
		transaction.setCommodity(hours);
		transaction.setAmount(new BigDecimal(amount));
		account(work, "effort").getEntries().add(transaction);
	}

	/** A work package handed over as a file knows the project it is a part of. */
	@Test
	void aWorkPackageInAFileOfItsOwnKnowsItsProject(@TempDir Path directory) throws IOException {
		Work project = work(null, "Project");
		project.getDimensions().add(calendar);
		Work design = work(project, "Design", "2026-09-07", "2026-09-18");
		Work build = work(project, "Build", "2026-09-14", "2026-10-02");
		WorkSupport.depend(build, design);
		build.setDeadline(day("2026-10-01"));
		AccountingSupport.identify(project);
		assertThat(KeySupport.check(project)).isEmpty();

		ResourceSet resourceSet = resourceSet();
		resourceSet.createResource(uri(directory, "project.xmi")).getContents().add(project);
		resourceSet.createResource(uri(directory, "build.xmi")).getContents().add(build);
		for (Resource resource : resourceSet.getResources()) {
			resource.save(null);
		}
		assertThat(Files.readString(directory.resolve("build.xmi"))).contains("project.xmi#//@work[id='design']");

		ResourceSet another = resourceSet();
		Work loaded = (Work) another.getResource(uri(directory, "build.xmi"), true).getContents().getFirst();
		assertThat(another.getResources()).hasSize(1);
		assertThat(((Work) loaded.getSubject()).getName()).isEqualTo("Project");
		assertThat(loaded.getDeadline()).isEqualTo(day("2026-10-01"));
		assertThat(loaded.isWithinDeadline()).isFalse();
		assertThat(loaded.getDependencies()).singleElement().satisfies(dependency -> {
			assertThat(dependency.getPredecessor().getName()).isEqualTo("Design");
			assertThat(dependency.isSatisfied()).isFalse();
		});
	}

	private static URI uri(Path directory, String name) {
		return URI.createFileURI(directory.resolve(name).toString());
	}

	private static ResourceSet resourceSet() {
		ResourceSet ret = new ResourceSetImpl();
		ret.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
		ret.getPackageRegistry().put(CorePackage.eNS_URI, CorePackage.eINSTANCE);
		return ret;
	}

}
