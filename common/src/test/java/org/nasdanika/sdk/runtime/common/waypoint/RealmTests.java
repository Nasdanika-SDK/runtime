package org.nasdanika.sdk.runtime.common.waypoint;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.flow.Pump;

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

}
