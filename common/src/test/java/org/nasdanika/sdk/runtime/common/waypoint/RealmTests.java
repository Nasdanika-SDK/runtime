package org.nasdanika.sdk.runtime.common.waypoint;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.flow.Pump;
import org.nasdanika.sdk.runtime.common.waypoint.Realms.LockedReadWriteRealm;

/**
 * Realms: a pump, and a lock. The realm waypoint is in the waypoint tests.
 */
class RealmTests {

	@Test
	void aCommandThatFailsFailsItsCallerAndNotThePump() {
		Pump pump = new Pump();
		List<String> ledger = new ArrayList<>();

		assertThatThrownBy(() -> pump.execute(p -> {
			throw new IllegalStateException("insufficient funds");
		})).isInstanceOf(IllegalStateException.class).hasMessage("insufficient funds");

		pump.execute(p -> ledger.add("still working"));
		int size = pump.apply(p -> ledger.size());
		assertThat(size).isEqualTo(1);
	}

	@Test
	void aSubmittedCommandThatFailsFailsItsStageAndNotThePump() {
		Pump pump = new Pump();
		CompletableFuture<Integer> failed = pump.<Integer>submit(p -> {
			throw new IllegalStateException("closed");
		}).toCompletableFuture();
		CompletableFuture<String> next = pump.submit(p -> "next").toCompletableFuture();

		pump.settle();

		assertThat(failed).isCompletedExceptionally();
		assertThat(next).isCompletedWithValue("next");
	}

	@Test
	void aCommandIssuedByATaskOfThePumpRunsAtOnce() {
		Pump pump = new Pump();
		List<String> log = new ArrayList<>();
		pump.execute(() -> {
			pump.execute(p -> log.add("command")); // Inside the realm already: no nested pumping
			log.add("task");
		});

		pump.settle();

		assertThat(log).containsExactly("command", "task");
	}

	@Test
	void aCommandReceivesThePump() {
		Pump pump = new Pump();
		Pump received = pump.apply(p -> p);
		assertThat(received).isSameAs(pump);
	}

	@Test
	void aLensOnAnExclusiveRealmIsExclusive() {
		Pump pump = new Pump();
		List<String> ledger = new ArrayList<>(List.of("debit 100"));
		ExclusiveRealm<List<String>> entries = pump.adapt(p -> ledger);
		ExclusiveRealm<Integer> count = entries.adapt(List::size);

		entries.execute(list -> list.add("credit 100"));

		int size = count.apply(n -> n);
		assertThat(size).isEqualTo(2);
	}

	@Test
	void aRealmCanBeSeenThroughALens() {
		Realm<List<String>> ledger = Realms.exclusive(new ArrayList<>(List.of("debit 100", "credit 100")));
		Realm<Integer> count = ledger.adapt(List::size);

		ledger.execute(entries -> entries.add("fee 1"));

		int entries = count.apply(size -> size);
		assertThat(entries).isEqualTo(3);
	}

	@Test
	void commandsThatReadRunSideBySide() throws Exception {
		ReadWriteRealm<List<String>, List<String>> ledger = Realms.readWrite(new ArrayList<>(List.of("debit 100")));
		CyclicBarrier both = new CyclicBarrier(2);

		// Each waits for the other inside the realm, so they are there at the same time
		CompletableFuture<Integer> other = CompletableFuture.supplyAsync(() -> ledger.getReadRealm().apply(entries -> meet(both, entries)));
		int size = ledger.getReadRealm().apply(entries -> meet(both, entries));

		assertThat(size).isEqualTo(1);
		assertThat(other.get(10, TimeUnit.SECONDS)).isEqualTo(1);
	}

	private static int meet(CyclicBarrier barrier, List<String> entries) {
		try {
			barrier.await(10, TimeUnit.SECONDS);
			return entries.size();
		} catch (Exception e) {
			throw new IllegalStateException(e);
		}
	}

	@Test
	void commandsThatWriteRunAlone() throws Exception {
		// tag::readwrite[]
		LockedReadWriteRealm<List<String>> ledger = Realms.readWrite(new ArrayList<>());
		try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
			for (int i = 0; i < 1000; i++) {
				executor.execute(() -> ledger.getWriteRealm()
						.execute(entries -> entries.add("entry"))); // <1>
			}
		}
		int size = ledger.getReadRealm().apply(List::size); // <2>
		// end::readwrite[]
		assertThat(size).isEqualTo(1000);
	}

	@Test
	void aCommandThatWritesMayIssueOthersAndOneThatReadsMayNotWrite() {
		LockedReadWriteRealm<List<String>> ledger = Realms.readWrite(new ArrayList<>());

		ledger.getWriteRealm().execute(entries -> {
			ledger.getWriteRealm().execute(e -> e.add("debit 100"));
			int size = ledger.getReadRealm().apply(List::size);
			assertThat(size).isEqualTo(1);
		});

		assertThatThrownBy(() -> ledger.getReadRealm().execute(entries -> ledger.getWriteRealm().execute(e -> e.add("credit 100"))))
				.isInstanceOf(IllegalStateException.class)
				.hasMessageContaining("write realm");

		// The lock is not left behind
		ReadWriteRealm<Integer, Integer> count = ledger.adapt(List::size);
		int size = count.getWriteRealm().apply(c -> c);
		assertThat(size).isEqualTo(1);
	}

}
