package org.example.library.book;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

import org.eclipse.emf.cdo.session.CDOSession;
import org.example.library.Book;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.nasdanika.sdk.runtime.cdo.client.CDOClient;
import org.nasdanika.sdk.runtime.cdo.client.CDORealm;
import org.nasdanika.sdk.runtime.cdo.server.CDOServer;
import org.nasdanika.sdk.runtime.cdo.server.h2.H2Databases;
import org.nasdanika.sdk.runtime.common.telemetry.Telemetry;
import org.nasdanika.sdk.runtime.common.waypoint.ConflictException;

/**
 * Two change the same object.
 */
@Timeout(60)
class ConflictTests {

	private CDOServer server;
	private CDOClient client;
	private CDOSession desk;
	private CDOSession website;

	@BeforeEach
	void open() {
		server = CDOServer.builder().repository("library", H2Databases.memory()).start();
		client = server.client("library").build();
		client.inTransaction(Shelf::fill);
		desk = client.openSession();
		website = client.openSession();
	}

	@AfterEach
	void close() {
		client.close();
		server.close();
	}

	private static CDORealm realm(CDOSession session, CDORealm.Options options) {
		return new CDORealm(session, Telemetry.current(), options);
	}

	// tag::lend[]
	static boolean lend(CDORealm realm, String title) {
		return realm.inTransaction(transaction -> {
			Book book = Shelf.book(transaction, title);
			if (book.getCopies() == 0) {
				return false;
			}
			book.setCopies(book.getCopies() - 1);
			return true;
		});
	}
	// end::lend[]

	@Test
	void theSecondIsRefused() {
		// tag::refused[]
		CDORealm atTheDesk = new CDORealm(desk);
		CDORealm onTheWebsite = new CDORealm(website);

		assertThatThrownBy(() -> atTheDesk.inTransaction(transaction -> {
			Book book = Shelf.book(transaction, "Bridges"); // <1>
			book.setCopies(book.getCopies() - 1);
			lend(onTheWebsite, "Bridges"); // <2>
			return null;
		})).isInstanceOf(ConflictException.class); // <3>

		int copies = client.inView(view -> Shelf.book(view, "Bridges").getCopies());
		assertThat(copies).isZero();
		// end::refused[]
	}

	@Test
	void theNewsArrivesBetweenReadingAndWriting() {
		CDORealm atTheDesk = new CDORealm(desk);
		CDORealm onTheWebsite = new CDORealm(website);
		// tag::news[]
		assertThatThrownBy(() -> atTheDesk.inTransaction(transaction -> {
			Book book = Shelf.book(transaction, "Tunnels");
			int copies = book.getCopies(); // <1>
			lend(onTheWebsite, "Tunnels");
			while (book.getCopies() == copies) { // <2>
				Thread.onSpinWait();
			}
			book.setCopies(copies - 1); // <3>
			return null;
		})).isInstanceOf(ConflictException.class);
		// end::news[]
		int copies = client.inView(view -> Shelf.book(view, "Tunnels").getCopies());
		assertThat(copies).isEqualTo(2);
	}

	@Test
	void theSecondAttemptBeginsWithTheNews() {
		CDORealm atTheDesk = realm(desk, CDORealm.Options.DEFAULT.withAttempts(2));
		CDORealm onTheWebsite = new CDORealm(website);
		int left = atTheDesk.inTransaction(transaction -> {
			Book book = Shelf.book(transaction, "Tunnels");
			int copies = book.getCopies();
			if (copies == 3) {
				lend(onTheWebsite, "Tunnels");
				while (book.getCopies() == copies) {
					Thread.onSpinWait();
				}
			}
			book.setCopies(copies - 1);
			return copies - 1;
		});
		assertThat(left).isEqualTo(1);
	}

	@Test
	void newsAboutWhatIsNotChangedIsNotAConflict() {
		CDORealm atTheDesk = new CDORealm(desk);
		CDORealm onTheWebsite = new CDORealm(website);
		atTheDesk.inTransaction(transaction -> {
			Book tunnels = Shelf.book(transaction, "Tunnels");
			lend(onTheWebsite, "Tunnels");
			while (tunnels.getCopies() == 3) {
				Thread.onSpinWait();
			}
			Shelf.book(transaction, "Bridges").setCopies(5);
			return null;
		});
		int copies = client.inView(view -> Shelf.book(view, "Bridges").getCopies());
		assertThat(copies).isEqualTo(5);
	}

	@Test
	void anObjectGoesWhileItIsInUse() {
		CDORealm atTheDesk = new CDORealm(desk);
		CDORealm onTheWebsite = new CDORealm(website);
		assertThatThrownBy(() -> atTheDesk.inTransaction(transaction -> {
			Book book = Shelf.book(transaction, "Bridges");
			onTheWebsite.inTransaction(other -> {
				Book same = Shelf.book(other, "Bridges");
				same.getAuthor().getBooks().remove(same);
				Shelf.library(other).getBooks().remove(same);
				return null;
			});
			while (Shelf.library(transaction).getBooks().size() == 2) {
				Thread.onSpinWait();
			}
			book.setCopies(7);
			return null;
		})).isInstanceOf(ConflictException.class);
	}

	@Test
	void theLastCopyIsLentOnce() throws Exception {
		// tag::attempts[]
		CDORealm.Options options = CDORealm.Options.DEFAULT.withAttempts(20); // <1>
		CDORealm atTheDesk = realm(desk, options);
		CDORealm onTheWebsite = realm(website, options);

		List<Callable<Boolean>> readers = IntStream.range(0, 10)
				.<Callable<Boolean>>mapToObj(i ->
						() -> lend(i % 2 == 0 ? atTheDesk : onTheWebsite, "Tunnels"))
				.toList();
		int lent = 0;
		try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
			for (var reader: executor.invokeAll(readers)) {
				lent += reader.get() ? 1 : 0;
			}
		}
		assertThat(lent).isEqualTo(3); // <2>
		// end::attempts[]
	}

	@Test
	void writersOfOneRealmCanWaitForEachOther() throws Exception {
		// tag::sequential[]
		CDORealm atTheDesk = realm(desk, CDORealm.Options.DEFAULT.withSequentialWrites()); // <1>
		// end::sequential[]
		List<Callable<Boolean>> readers = IntStream.range(0, 10)
				.<Callable<Boolean>>mapToObj(_ -> () -> lend(atTheDesk, "Tunnels"))
				.toList();
		int lent = 0;
		try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
			for (var reader: executor.invokeAll(readers)) {
				lent += reader.get() ? 1 : 0;
			}
		}
		assertThat(lent).isEqualTo(3);
	}

	@Test
	void differentObjectsDoNotConflict() {
		CDORealm atTheDesk = new CDORealm(desk);
		CDORealm onTheWebsite = new CDORealm(website);
		atTheDesk.inTransaction(transaction -> {
			Shelf.book(transaction, "Bridges").setCopies(7);
			return lend(onTheWebsite, "Tunnels");
		});
		int copies = client.inView(view -> Shelf.book(view, "Bridges").getCopies() + Shelf.book(view, "Tunnels").getCopies());
		assertThat(copies).isEqualTo(9);
	}

	@Test
	void anObjectThatIsGoneIsAConflictToo() {
		CDORealm atTheDesk = new CDORealm(desk);
		CDORealm onTheWebsite = new CDORealm(website);
		assertThatThrownBy(() -> atTheDesk.inTransaction(transaction -> {
			Shelf.book(transaction, "Bridges").setCopies(7);
			onTheWebsite.inTransaction(other -> {
				Book book = Shelf.book(other, "Bridges");
				book.getAuthor().getBooks().remove(book);
				Shelf.library(other).getBooks().remove(book);
				return null;
			});
			return null;
		})).isInstanceOf(ConflictException.class);
	}

}
