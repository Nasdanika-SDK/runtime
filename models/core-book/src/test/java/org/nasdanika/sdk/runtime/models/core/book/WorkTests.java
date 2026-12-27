package org.nasdanika.sdk.runtime.models.core.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.nasdanika.sdk.runtime.models.core.book.RoleTests.actor;
import static org.nasdanika.sdk.runtime.models.core.book.RoleTests.role;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.example.policy.Policy;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.models.core.CoreFactory;
import org.nasdanika.sdk.runtime.models.core.Document;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingFactory;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Conversion;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.Statement;
import org.nasdanika.sdk.runtime.models.core.accounting.Transaction;
import org.nasdanika.sdk.runtime.models.core.kind.Kind;
import org.nasdanika.sdk.runtime.models.core.kind.KindFactory;
import org.nasdanika.sdk.runtime.models.core.kind.KindReference;
import org.nasdanika.sdk.runtime.models.core.occupancy.Dimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyFactory;
import org.nasdanika.sdk.runtime.models.core.related.RelatedFactory;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Actor;
import org.nasdanika.sdk.runtime.models.core.util.AccountingSupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.models.core.work.Dependency;
import org.nasdanika.sdk.runtime.models.core.work.TemporalConstraint;
import org.nasdanika.sdk.runtime.models.core.work.WorkFactory;
import org.nasdanika.sdk.runtime.models.core.work.WorkReference;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * The work chapter: a small project, from its breakdown to who does what, and the work on a ledger
 * of the accounting chapter.
 */
class WorkTests {

	final Dimension calendar = OccupancyFactory.eINSTANCE.createDimension();
	final Kind phase = kind("Phase");
	final Kind workPackage = kind("Work package");
	final Work project;
	final Work design;
	final Work build;

	WorkTests() {
		calendar.setName("Calendar");
		calendar.setComparator("iso8601");

		// tag::breakdown[]
		Work project = work(null, "Customer portal");
		Work architecture = work(project, "Architecture", phase);
		Work design = work(architecture, "Interfaces");
		Work delivery = work(project, "Delivery", phase);
		Work build = work(delivery, "Portal", workPackage);

		assertThat(project.getAllWork()).containsExactly(architecture, design, delivery, build); // <1>
		assertThat(build.getSubject()).isSameAs(delivery); // <2>
		// end::breakdown[]
		this.project = project;
		this.design = design;
		this.build = build;
	}

	static Kind kind(String name) {
		Kind kind = KindFactory.eINSTANCE.createKind();
		kind.setName(name);
		return kind;
	}

	// tag::work[]
	/** Work on an element, or on its own if there is none. */
	static Work work(Workable subject, String name, Kind... kinds) {
		Work work = CoreFactory.eINSTANCE.createWork(); // <1>
		work.setName(name);
		for (Kind kind: kinds) {
			KindReference reference = KindFactory.eINSTANCE.createKindReference();
			reference.setTarget(kind); // <2>
			work.getKinds().add(reference);
		}
		if (subject != null) {
			subject.getWork().add(work); // <3>
		}
		return work;
	}
	// end::work[]

	@Test
	void aPlanAndItsBaseline() {
		// tag::plan[]
		WorkSupport.plan(design, calendar, "2026-11-02", "2026-11-13"); // <1>
		WorkSupport.plan(build, calendar, "2026-11-16", "2026-12-18");
		assertThat(project.getStart()).hasToString("2026-11-02"); // <2>
		assertThat(project.getEnd()).hasToString("2026-12-18");

		WorkSupport.plan(design, calendar, "2026-11-02", "2026-11-20"); // <3>
		assertThat(design.getEnd()).hasToString("2026-11-20");
		assertThat(design.getOccupancies()).hasSize(2);
		// end::plan[]

		// tag::dependency[]
		Dependency dependency = WorkSupport.depend(build, design); // <1>
		assertThat(dependency.isSatisfied()).isFalse(); // <2>
		assertThat(WorkSupport.conflicts(project)).containsExactly(dependency);

		dependency.setConstraint(TemporalConstraint.START_TO_START);
		dependency.setLag("P14D"); // <3>
		assertThat(dependency.isSatisfied()).isTrue();
		// end::dependency[]
	}

	@Test
	void aDeadline() {
		// tag::deadline[]
		design.setDeadline(LocalDate.parse("2026-11-20")); // <1>
		WorkSupport.plan(design, calendar, "2026-11-02", "2026-11-13");
		assertThat(design.isWithinDeadline()).isTrue();

		WorkSupport.plan(design, calendar, "2026-11-02", "2026-11-25"); // <2>
		assertThat(design.isWithinDeadline()).isFalse();
		assertThat(WorkSupport.late(project)).containsExactly(design); // <3>
		// end::deadline[]
	}

	@Test
	void aTemplate() {
		// tag::template[]
		WorkSupport.plan(project, calendar, "2026-11-02", null);
		WorkSupport.plan(design, calendar, "P0D", "P11D"); // <1>
		WorkSupport.plan(build, calendar, "P14D", "P46D");
		assertThat(project.getEnd()).hasToString("2026-12-18");

		WorkSupport.plan(project, calendar, "2027-02-01", null);
		assertThat(build.getStart()).hasToString("2027-02-15"); // <2>
		// end::template[]
	}

	@Test
	void whoDoesWhat() {
		Actor nadia = actor("nadia", "Nadia");
		Actor tom = actor("tom", "Tom");
		// tag::raci[]
		design.getRoles().add(role("Responsible", nadia));
		design.getRoles().add(role("Accountable", nadia));
		design.getRoles().add(role("Consulted", tom)); // <1>

		LocalDate today = LocalDate.parse("2026-11-09");
		assertThat(letters(design, nadia, today)).isEqualTo("RA");
		assertThat(letters(design, tom, today)).isEqualTo("C");
		// end::raci[]
	}

	// tag::letters[]
	/** A cell of a RACI matrix. */
	static String letters(Work work, AbstractActor actor, LocalDate date) {
		StringBuilder cell = new StringBuilder();
		for (String role: List.of("Responsible", "Accountable", "Consulted", "Informed")) {
			if (WorkSupport.actors(work, role, date).contains(actor)) { // <1>
				cell.append(role.charAt(0));
			}
		}
		return cell.toString();
	}
	// end::letters[]

	@Test
	void whatWorkAffectsAndWhereElseItIs() {
		Statement november = AccountingFactory.eINSTANCE.createStatement();
		// tag::affects[]
		Relationship affects = RelatedFactory.eINSTANCE.createRelationship();
		affects.setName("affects");
		affects.setTarget(november); // <1>
		build.getRelationships().add(affects);
		assertThat(build.getDependencies()).isEmpty();
		// end::affects[]

		// tag::reference[]
		Work release = work(null, "Release 1");
		WorkReference portal = WorkFactory.eINSTANCE.createWorkReference();
		portal.setTarget(build);
		release.getWork().add(portal); // <1>
		assertThat(release.getAllWork()).isEmpty(); // <2>
		// end::reference[]
	}

	@Test
	void whatWorkIsGivenAndWhatItMakes() {
		Policy policy = Retention.policy();
		Document report = CoreFactory.eINSTANCE.createDocument();
		// tag::payloads[]
		WorkSupport.addInput(design, policy, null); // <1>
		WorkSupport.addOutput(design, report, null);
		WorkSupport.addInput(build, report, null); // <2>

		assertThat(build.getInputs().getFirst().getTarget())
				.isSameAs(design.getOutputs().getFirst().getTarget());
		// end::payloads[]
		assertThat(design.getDependencies()).isEmpty();
	}

	/** Hours at a rate, in dollars. */
	static Commodity hours(Ledger ledger) {
		Commodity dollars = AccountingFactory.eINSTANCE.createCommodity();
		dollars.setCode("USD");
		dollars.setFractionDigits(2);
		ledger.setCurrency(dollars);
		Commodity hour = AccountingFactory.eINSTANCE.createCommodity();
		hour.setCode("HOUR");
		hour.setFractionDigits(2);
		Conversion rate = AccountingFactory.eINSTANCE.createConversion();
		rate.setTarget(dollars);
		rate.setBuy(new BigDecimal("140"));
		hour.getConversions().add(rate);
		ledger.getCommodities().addAll(List.of(dollars, hour));
		return hour;
	}

	// tag::book[]
	/** Books an amount to an account of work, such as its estimate or what it took. */
	static void book(Work work, String account, Commodity commodity, String amount) {
		Account ledgerAccount = AccountingFactory.eINSTANCE.createAccount();
		ledgerAccount.setId(account); // <1>
		work.getAccounts().add(ledgerAccount);
		Transaction entry = AccountingFactory.eINSTANCE.createTransaction();
		entry.setCommodity(commodity);
		entry.setAmount(new BigDecimal(amount));
		ledgerAccount.getEntries().add(entry);
	}
	// end::book[]

	@Test
	void whatAProjectTakes() {
		Commodity hour = hours(project);
		Commodity dollars = project.getCurrency();
		// tag::takes[]
		book(design, "estimate", hour, "40");
		book(design, "actual", hour, "46");
		book(build, "estimate", hour, "200");
		book(build, "estimate", dollars, "1200"); // <1>

		assertThat(project.balance("estimate", hour, null)).isEqualByComparingTo("240"); // <2>
		assertThat(project.balance("actual", hour, null)).isEqualByComparingTo("46");
		assertThat(AccountingSupport.value(project, "estimate", dollars, null))
				.isEqualByComparingTo("34800"); // <3>
		// end::takes[]
	}

	@Test
	void workOnTheBooks() {
		Ledger household = AccountingFactory.eINSTANCE.createLedger();
		Commodity hour = hours(household);
		Account checking = AccountingFactory.eINSTANCE.createAccount();
		household.getAccounts().add(checking);
		Statement november = AccountingFactory.eINSTANCE.createStatement();
		november.setName("November");
		checking.getEntries().add(november);
		Transaction fee = AccountingFactory.eINSTANCE.createTransaction();
		november.getEntries().add(fee);
		// tag::books[]
		Work close = work(november, "Close November"); // <1>
		Work ask = work(fee, "Ask the bank what the fee is for"); // <2>
		WorkSupport.depend(close, ask);
		book(close, "effort", hour, "0.5");
		book(ask, "effort", hour, "0.25");

		assertThat(november.getAllWork()).containsExactly(close);
		assertThat(household.balance("effort", hour, null)).isEqualByComparingTo("0.75"); // <3>
		assertThat(checking.balance(hour, null)).isEqualByComparingTo("0"); // <4>
		// end::books[]
	}

}
