package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.cdo.transaction.CDOTransaction;
import org.eclipse.emf.cdo.view.CDOView;
import org.eclipse.emf.spi.cdo.DefaultCDOMerger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDORealm;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;

/**
 * The past, and more than one present.
 */
class HistoryTests {

	private CDOServer server;
	private CDOClient client;
	private CDOSession session;

	@BeforeEach
	void open() {
		server = CDOServer.builder().repository("library", H2Databases.memory()).start();
		client = server.client("library").build();
		client.inTransaction(Shelf::fill);
		session = client.openSession();
	}

	@AfterEach
	void close() {
		client.close();
		server.close();
	}

	private static void setCopies(CDORealm realm, String title, int copies, String comment) {
		// tag::comment[]
		realm.inTransaction(transaction -> {
			transaction.setCommitComment(comment);
			Shelf.book(transaction, title).setCopies(copies);
			return null;
		});
		// end::comment[]
	}

	@Test
	void theCommitsAndAViewOfThePast() {
		CDORealm realm = new CDORealm(session);
		setCopies(realm, "Bridges", 5, "Donation");
		setCopies(realm, "Bridges", 4, "Lost one");

		// tag::log[]
		List<CDOCommitInfo> log = new ArrayList<>();
		CDOBranch main = session.getBranchManager().getMainBranch();
		session.getCommitInfoManager().getCommitInfos( // <1>
				main, CDOBranch.UNSPECIFIED_DATE, CDOBranch.UNSPECIFIED_DATE, log::add);
		assertThat(log).extracting(CDOCommitInfo::getComment)
				.startsWith("Lost one", "Donation"); // <2>
		// end::log[]

		// tag::past[]
		long donation = log.get(1).getTimeStamp();
		CDOView then = session.openView(donation); // <1>
		try {
			assertThat(Shelf.book(then, "Bridges").getCopies()).isEqualTo(5);
		} finally {
			then.close();
		}
		// end::past[]
	}

	@Test
	void aBranch() {
		// tag::branch[]
		session.getBranchManager().getMainBranch().createBranch("inventory"); // <1>
		CDORealm main = new CDORealm(session);
		CDORealm inventory = new CDORealm(session, Telemetry.current(),
				CDORealm.Options.DEFAULT.withBranch("MAIN/inventory")); // <2>

		setCopies(inventory, "Bridges", 0, "Not on the shelf");
		setCopies(main, "Tunnels", 2, "Lent");

		int copies = main.inView(view -> Shelf.book(view, "Bridges").getCopies());
		assertThat(copies).isEqualTo(1); // <3>
		// end::branch[]

		// tag::merge[]
		main.inTransaction(transaction -> {
			CDOBranch branch = session.getBranchManager().getBranch("MAIN/inventory");
			transaction.merge(branch.getHead(), new DefaultCDOMerger.PerFeature.ManyValued()); // <1>
			return null;
		});
		main.inView(view -> {
			assertThat(Shelf.book(view, "Bridges").getCopies()).isZero();
			assertThat(Shelf.book(view, "Tunnels").getCopies()).isEqualTo(2);
			return null;
		});
		// end::merge[]
	}

	@Test
	void aTransactionByHand() throws Exception {
		// tag::byhand[]
		CDOTransaction transaction = session.openTransaction();
		try {
			Shelf.book(transaction, "Bridges").setCopies(2);
			transaction.commit(); // <1>
			Shelf.book(transaction, "Bridges").setCopies(3);
			transaction.rollback(); // <2>
			assertThat(Shelf.book(transaction, "Bridges").getCopies()).isEqualTo(2);
		} finally {
			transaction.close();
		}
		// end::byhand[]
	}

}
