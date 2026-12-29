package org.nasdanika.sdk.runtime.common.waypoint;

import java.util.function.Function;

/**
 * State that is read in one realm and changed in another. Whoever issues a command says which of the
 * two it is, and the implementation does with it what its state needs: one with a lock runs reads
 * side by side and a write alone, and one over a repository gives every command a view or a
 * transaction of its own.
 *
 * <p>
 * It is not a {@link Realm}: somebody who holds a {@code Realm} does not know whether the command they
 * are about to issue reads or writes, and neither would this one.
 *
 * <p>
 * The write realm is a {@link Realm} and not necessarily an {@link ExclusiveRealm}. Making writers wait
 * for each other is one way to keep them apart. Letting them run side by side and refusing the one
 * that comes second, with a {@link ConflictException}, is another. An implementation that makes them
 * wait says so by narrowing the return type, as {@link Realms#readWrite(Object)} does.
 *
 * @param <R> The type of the state for reading
 * @param <W> The type of the state for writing. It can be read as well, so a command for reading can
 * run in the write realm
 */
// tag::readwrite[]
public interface ReadWriteRealm<R, W extends R> {

	/**
	 * Commands that do not change the state.
	 */
	Realm<R> getReadRealm();

	/**
	 * Commands that may change the state. What a command has changed is there for others when it
	 * has returned, and is not there if it has failed, as far as the state can be restored.
	 */
	Realm<W> getWriteRealm();
	// end::readwrite[]

	/**
	 * Both realms seen through the same lens, see {@link Realm#adapt(Function)}.
	 */
	default <T> ReadWriteRealm<T, T> adapt(Function<? super R, ? extends T> adapter) {
		ReadWriteRealm<R, W> self = this;
		return new ReadWriteRealm<>() {

			@Override
			public Realm<T> getReadRealm() {
				return self.getReadRealm().adapt(adapter);
			}

			@Override
			public Realm<T> getWriteRealm() {
				return self.getWriteRealm().adapt(adapter);
			}

		};
	}

}
