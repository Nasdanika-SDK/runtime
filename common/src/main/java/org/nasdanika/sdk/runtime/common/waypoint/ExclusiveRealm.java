package org.nasdanika.sdk.runtime.common.waypoint;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * A realm in which at most one command runs at a time, and the others wait their turn. The type
 * carries the promise and adds no methods. The runtime's {@code Pump} is one, and so is a realm
 * made by {@link Realms#exclusive(Object)}.
 *
 * @param <S> The type of the guarded state
 */
public interface ExclusiveRealm<S> extends Realm<S> {

	/**
	 * A lens on an exclusive realm is exclusive, since the adapter and the command run inside this
	 * realm.
	 */
	@Override
	default <T> ExclusiveRealm<T> adapt(Function<? super S, ? extends T> adapter) {
		ExclusiveRealm<S> self = this;
		return new ExclusiveRealm<>() {

			@Override
			public void execute(Consumer<? super T> command) {
				self.execute(state -> command.accept(adapter.apply(state)));
			}

			@Override
			public <R> R apply(Function<? super T, ? extends R> command) {
				return self.apply(state -> command.apply(adapter.apply(state)));
			}

		};
	}

}
