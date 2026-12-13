package org.nasdanika.sdk.runtime.common.waypoint;

import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Realms over plain state. The runtime's {@code Pump} is an exclusive realm of its own: to guard
 * state with a pump, adapt it, as in {@code pump.adapt(p -> state)}.
 */
public final class Realms {

	private Realms() {

	}

	/**
	 * A realm that guards the state with a lock: one command at a time, on the calling thread.
	 * Re-entrant, so a command may issue commands.
	 */
	public static <S> ExclusiveRealm<S> exclusive(S state) {
		ReentrantLock lock = new ReentrantLock();
		return new ExclusiveRealm<>() {

			@Override
			public void execute(Consumer<? super S> command) {
				lock.lock();
				try {
					command.accept(state);
				} finally {
					lock.unlock();
				}
			}

			@Override
			public <T> T apply(Function<? super S, ? extends T> command) {
				lock.lock();
				try {
					return command.apply(state);
				} finally {
					lock.unlock();
				}
			}

		};
	}

}
