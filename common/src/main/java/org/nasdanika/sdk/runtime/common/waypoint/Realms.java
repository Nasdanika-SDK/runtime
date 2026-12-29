package org.nasdanika.sdk.runtime.common.waypoint;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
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
		return new ExclusiveLockedRealm<>(state, new ReentrantLock(), () -> {});
	}

	/**
	 * What {@link #readWrite(Object)} returns: a command that writes runs alone, and the type says so.
	 */
	public interface LockedReadWriteRealm<S> extends ReadWriteRealm<S, S> {

		@Override
		ExclusiveRealm<S> getWriteRealm();

	}

	/**
	 * Realms that guard the state with a read-write lock, on the calling thread: any number of commands
	 * that read at a time, or one that writes. A command that writes may issue commands of both kinds,
	 * and one that reads may issue others that read.
	 *
	 * <p>
	 * A command that reads and issues one that writes would wait for itself, so it fails with an
	 * {@link IllegalStateException}. Such a command writes, and belongs in the write realm as a whole.
	 *
	 * <p>
	 * A lock does not undo: what a command had changed before it failed stays changed.
	 */
	public static <S> LockedReadWriteRealm<S> readWrite(S state) {
		ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
		Realm<S> readRealm = new LockedRealm<>(state, lock.readLock(), () -> {});
		ExclusiveRealm<S> writeRealm = new ExclusiveLockedRealm<>(state, lock.writeLock(), () -> {
			if (lock.getReadHoldCount() > 0 && !lock.isWriteLockedByCurrentThread()) {
				throw new IllegalStateException("A command that reads issued one that writes. Issue the whole of it in the write realm");
			}
		});
		return new LockedReadWriteRealm<>() {

			@Override
			public Realm<S> getReadRealm() {
				return readRealm;
			}

			@Override
			public ExclusiveRealm<S> getWriteRealm() {
				return writeRealm;
			}

		};
	}

	private static class LockedRealm<S> implements Realm<S> {

		private final S state;
		private final Lock lock;
		private final Runnable check;

		/**
		 * @param check Runs before the lock is taken, and fails if the calling thread must not take it
		 */
		LockedRealm(S state, Lock lock, Runnable check) {
			this.state = state;
			this.lock = lock;
			this.check = check;
		}

		@Override
		public void execute(Consumer<? super S> command) {
			apply(theState -> {
				command.accept(theState);
				return null;
			});
		}

		@Override
		public <T> T apply(Function<? super S, ? extends T> command) {
			check.run();
			lock.lock();
			try {
				return command.apply(state);
			} finally {
				lock.unlock();
			}
		}

	}

	private static final class ExclusiveLockedRealm<S> extends LockedRealm<S> implements ExclusiveRealm<S> {

		ExclusiveLockedRealm(S state, Lock lock, Runnable check) {
			super(state, lock, check);
		}

		@Override
		public <T> ExclusiveRealm<T> adapt(Function<? super S, ? extends T> adapter) {
			return ExclusiveRealm.super.adapt(adapter);
		}

	}

}
