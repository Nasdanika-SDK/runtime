package org.nasdanika.sdk.runtime.common.flow;

import static org.assertj.core.api.Assertions.assertThat;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Flow;
import java.util.concurrent.Flow.Publisher;
import java.util.concurrent.Flow.Subscriber;
import java.util.concurrent.Flow.Subscription;
import java.util.concurrent.SubmissionPublisher;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

import org.assertj.core.api.InstanceOfAssertFactories;
import org.junit.jupiter.api.Test;
import org.nasdanika.sdk.runtime.common.flow.Operator.Port;

/**
 * {@code a - b} as an {@link Operator}: two inputs of one value each, an output of the difference,
 * and an error port for operands that are not numbers.
 */
class TestOperator {

	@Test
	void subtract() {
		Subtract subtract = new Subtract();
		Recorder differences = new Recorder();
		Recorder errors = new Recorder();

		// The first way of settling demand: outputs and errors are connected before inputs are bound
		Operator<Object, Number, IllegalArgumentException> unconnected = subtract
				.getOutputPorts().getFirst().connect(differences)
				.getErrorPorts().getFirst().connect(errors);
		assertThat(unconnected.getOutputPorts()).isEmpty();
		assertThat(unconnected.getErrorPorts()).isEmpty();
		assertThat(unconnected.getInputPorts()).extracting(Port::getName).containsExactly("a", "b");

		Value<Object> a = new Value<>(10);
		SubmissionPublisher<List<Object>> b = new SubmissionPublisher<>(Runnable::run, Flow.defaultBufferSize());

		// Progressive binding: position 0 of each view is the next port still unbound
		Operator<Object, Number, IllegalArgumentException> withA = unconnected.getInputPorts().getFirst().bind(a);
		assertThat(withA.getInputPorts()).extracting(Port::getName).containsExactly("b");
		Operator<Object, Number, IllegalArgumentException> bound = withA.getInputPorts().getFirst().bind(b);
		assertThat(bound.getInputPorts()).isEmpty();

		// A binding is used as it is, and a plain publisher is wrapped
		assertThat(subtract.minuend.source).isSameAs(a);
		assertThat(subtract.subtrahend.source).isInstanceOf(Window.class);

		assertThat(differences.items).as("b holds fewer values than its lower bound").isEmpty();

		b.submit(List.of(3));
		assertThat(differences.items).containsExactly(List.of(7L));

		a.set(12); // A change of either operand recomputes: a - b only reads, and consumes nothing
		assertThat(differences.items).containsExactly(List.of(7L), List.of(9L));

		b.submit(List.of("three"));
		assertThat(differences.items).hasSize(2);
		assertThat(errors.items).singleElement().satisfies(item -> assertThat(item)
				.singleElement()
				.asInstanceOf(InstanceOfAssertFactories.throwable(IllegalArgumentException.class))
				.hasMessage("Cannot subtract three (String) from 12 (Integer)"));

		b.submit(List.of(4)); // An error is business as usual: the operator goes on
		assertThat(differences.items).containsExactly(List.of(7L), List.of(9L), List.of(8L));

		b.close(); // b keeps its last value, so a can still fire with it
		assertThat(differences.completed).isFalse();
		a.set(2.5);
		assertThat(differences.items).last().isEqualTo(List.of(-1.5));

		a.close(); // No more firings are possible
		assertThat(differences.completed).isTrue();
		assertThat(errors.completed).isTrue();
		assertThat(errors.items).hasSize(1);
	}

	/**
	 * A binding whose items are not lists of values, as a binding of a reactive list publishes
	 * batches of changes, cannot be bound to a port: it is followed.
	 */
	@Test
	void followBindingOfChanges() {
		Subtract subtract = new Subtract();
		Recorder differences = new Recorder();
		subtract.difference.connect(differences);
		subtract.failure.connect(new Recorder());

		Value<Object> value = new Value<>(10);
		AtomicLong version = new AtomicLong();
		Versions<Object> a = new Versions<>(value, Flows.map(value, v -> version.incrementAndGet()));

		subtract.minuend.follow(a); // subtract.minuend.bind(a) does not compile: the items are Longs
		subtract.subtrahend.bind(Flows.of(List.<Object>of(3)));
		assertThat(subtract.minuend.source).isSameAs(a);
		assertThat(differences.items).containsExactly(List.of(7L));

		value.set(12);
		assertThat(version).hasValue(2); // The value at subscription, then the change
		assertThat(differences.items).containsExactly(List.of(7L), List.of(9L));
	}

	/**
	 * A binding that publishes a version number for each change, and supplies the value.
	 */
	record Versions<T>(Supplier<List<T>> state, Publisher<Long> versions) implements Supplier<List<T>>, Publisher<Long> {

		@Override
		public List<T> get() {
			return state.get();
		}

		@Override
		public void subscribe(Subscriber<? super Long> subscriber) {
			versions.subscribe(subscriber);
		}

	}

	/**
	 * Subtracts its second input from its first. The inputs are typed {@link Number} under a base
	 * type of {@link Object}, so anything can be bound, and what is not a number is reported on the
	 * error port.
	 */
	static final class Subtract implements Operator<Object, Number, IllegalArgumentException> {

		final Input minuend = new Input("a");
		final Input subtrahend = new Input("b");
		final Difference difference = new Difference();
		final Failure failure = new Failure();

		@Override
		public List<InputPort<Object, Number, IllegalArgumentException>> getInputPorts() {
			return List.of(minuend, subtrahend);
		}

		@Override
		public List<OutputPort<Object, Number, IllegalArgumentException>> getOutputPorts() {
			return List.of(difference);
		}

		@Override
		public List<ErrorPort<Object, Number, IllegalArgumentException>> getErrorPorts() {
			return List.of(failure);
		}

		private void fire() {
			if (!minuend.isReady() || !subtrahend.isReady()) {
				return;
			}
			Object a = minuend.current();
			Object b = subtrahend.current();
			if (a instanceof Number x && b instanceof Number y) {
				difference.publish(isIntegral(x) && isIntegral(y) ? (Number) (x.longValue() - y.longValue()) : x.doubleValue() - y.doubleValue());
			} else {
				failure.publish(new IllegalArgumentException("Cannot subtract " + describe(b) + " from " + describe(a)));
			}
		}

		private static boolean isIntegral(Number number) {
			return number instanceof Integer || number instanceof Long || number instanceof Short || number instanceof Byte;
		}

		private static String describe(Object value) {
			return value + " (" + value.getClass().getSimpleName() + ")";
		}

		/**
		 * An ended input keeps its last value, so the operator ends when both inputs have ended, or
		 * when one has ended with nothing to contribute.
		 */
		private void ended() {
			if (minuend.ended && subtrahend.ended || minuend.ended && !minuend.isReady() || subtrahend.ended && !subtrahend.isReady()) {
				difference.publisher.close();
				failure.publisher.close();
			}
		}

		private void failed(Throwable throwable) {
			difference.publisher.closeExceptionally(throwable);
			failure.publisher.closeExceptionally(throwable);
		}

		final class Input implements InputPort<Object, Number, IllegalArgumentException> {

			private final String name;

			/**
			 * What the operator reads from when it fires: the binding itself, or the window that wraps
			 * a plain publisher.
			 */
			Supplier<?> source;

			boolean ended;

			Input(String name) {
				this.name = name;
			}

			@Override
			public Type getType() {
				return Number.class;
			}

			@Override
			public String getName() {
				return name;
			}

			@Override
			public int getLowerBound() {
				return 1;
			}

			@Override
			public int getUpperBound() {
				return 1;
			}

			@Override
			public Operator<Object, Number, IllegalArgumentException> bind(Publisher<? extends List<? extends Object>> publisher) {
				if (publisher instanceof Supplier<?> binding) {
					return follow(binding, publisher); // Recognized when the program runs
				}
				checkUnbound();
				Window window = new Window(getUpperBound(), Subtract.this::fire, this::ended, Subtract.this::failed);
				source = window;
				publisher.subscribe(window);
				return new View<>(Subtract.this).withoutInput(this);
			}

			@Override
			public <B extends Supplier<? extends List<? extends Object>> & Publisher<?>> Operator<Object, Number, IllegalArgumentException> follow(B binding) {
				return follow(binding, binding);
			}

			private Operator<Object, Number, IllegalArgumentException> follow(Supplier<?> state, Publisher<?> notices) {
				checkUnbound();
				source = state;
				notices.subscribe(new Notices());
				return new View<>(Subtract.this).withoutInput(this);
			}

			private void checkUnbound() {
				if (source != null) {
					throw new IllegalStateException("Merging publishers is not part of this test: " + name + " is bound already");
				}
			}

			boolean isReady() {
				return source != null && source.get() instanceof List<?> values && values.size() >= getLowerBound();
			}

			Object current() {
				return ((List<?>) source.get()).getLast();
			}

			private void ended() {
				ended = true;
				Subtract.this.ended();
			}

			/**
			 * Follows a binding. An item says that the sequence changed; the sequence is read from
			 * the binding when the operator fires.
			 */
			private final class Notices implements Subscriber<Object> {

				@Override
				public void onSubscribe(Subscription subscription) {
					subscription.request(Long.MAX_VALUE); // A binding coalesces: this never sees a backlog
				}

				@Override
				public void onNext(Object item) {
					fire();
				}

				@Override
				public void onError(Throwable throwable) {
					failed(throwable);
				}

				@Override
				public void onComplete() {
					ended();
				}

			}

		}

		/**
		 * What output and error ports share: a publisher of productions of one value each.
		 */
		abstract static class Production<T> implements Port<T>, Publisher<List<T>> {

			final SubmissionPublisher<List<T>> publisher = new SubmissionPublisher<>(Runnable::run, Flow.defaultBufferSize());

			private final String name;
			private final Class<T> type;

			Production(String name, Class<T> type) {
				this.name = name;
				this.type = type;
			}

			@Override
			public Type getType() {
				return type;
			}

			@Override
			public String getName() {
				return name;
			}

			@Override
			public int getLowerBound() {
				return 1;
			}

			@Override
			public int getUpperBound() {
				return 1;
			}

			@Override
			public void subscribe(Subscriber<? super List<T>> subscriber) {
				publisher.subscribe(subscriber);
			}

			void publish(T value) {
				publisher.submit(List.of(value));
			}

		}

		final class Difference extends Production<Number> implements OutputPort<Object, Number, IllegalArgumentException> {

			Difference() {
				super("difference", Number.class);
			}

			@Override
			public Operator<Object, Number, IllegalArgumentException> connect(Predicate<? super Publisher<? extends List<? extends Number>>> subscriber) {
				return subscriber.test(this) ? new View<>(Subtract.this).withoutOutput(this) : Subtract.this;
			}

		}

		final class Failure extends Production<IllegalArgumentException> implements ErrorPort<Object, Number, IllegalArgumentException> {

			Failure() {
				super("failure", IllegalArgumentException.class);
			}

			@Override
			public Operator<Object, Number, IllegalArgumentException> connect(Predicate<? super Publisher<? extends List<? extends IllegalArgumentException>>> subscriber) {
				return subscriber.test(this) ? new View<>(Subtract.this).withoutError(this) : Subtract.this;
			}

		}

	}

	/**
	 * The default mapper that wraps a plain publisher: it keeps the newest values, as many as the
	 * upper bound, and requests without limit, as an input that only reads does. It supplies what
	 * it holds, as a binding does.
	 */
	static final class Window implements Subscriber<List<?>>, Supplier<List<?>> {

		private final List<Object> values = new ArrayList<>();
		private final int capacity;
		private final Runnable changed;
		private final Runnable ended;
		private final Consumer<Throwable> failed;

		Window(int capacity, Runnable changed, Runnable ended, Consumer<Throwable> failed) {
			this.capacity = capacity;
			this.changed = changed;
			this.ended = ended;
			this.failed = failed;
		}

		@Override
		public List<?> get() {
			return List.copyOf(values);
		}

		@Override
		public void onSubscribe(Subscription subscription) {
			subscription.request(Long.MAX_VALUE);
		}

		@Override
		public void onNext(List<?> item) {
			if (item.isEmpty()) {
				return; // A production with no values: done, and nothing to hold
			}
			values.addAll(item);
			while (capacity != Port.UNBOUNDED && values.size() > capacity) {
				values.removeFirst(); // A reading window: the oldest is pushed out
			}
			changed.run();
		}

		@Override
		public void onError(Throwable throwable) {
			failed.accept(throwable);
		}

		@Override
		public void onComplete() {
			ended.run();
		}

	}

	/**
	 * A view of an operator that lists some of its ports. Binding or connecting a port obtained
	 * from the view takes effect on the operator, and returns this view without the port.
	 */
	static final class View<I, O, E> implements Operator<I, O, E> {

		private final Operator<I, O, E> operator;
		private final List<InputPort<I, O, E>> inputs;
		private final List<OutputPort<I, O, E>> outputs;
		private final List<ErrorPort<I, O, E>> errors;

		View(Operator<I, O, E> operator) {
			this(operator, operator.getInputPorts(), operator.getOutputPorts(), operator.getErrorPorts());
		}

		private View(Operator<I, O, E> operator, List<InputPort<I, O, E>> inputs, List<OutputPort<I, O, E>> outputs, List<ErrorPort<I, O, E>> errors) {
			this.operator = operator;
			this.inputs = inputs;
			this.outputs = outputs;
			this.errors = errors;
		}

		View<I, O, E> withoutInput(InputPort<I, O, E> port) {
			return new View<>(operator, without(inputs, port), outputs, errors);
		}

		View<I, O, E> withoutOutput(OutputPort<I, O, E> port) {
			return new View<>(operator, inputs, without(outputs, port), errors);
		}

		View<I, O, E> withoutError(ErrorPort<I, O, E> port) {
			return new View<>(operator, inputs, outputs, without(errors, port));
		}

		private static <P> List<P> without(List<P> ports, P port) {
			return ports.stream().filter(p -> p != port).toList();
		}

		@Override
		public List<InputPort<I, O, E>> getInputPorts() {
			return inputs.stream().<InputPort<I, O, E>>map(InputView::new).toList();
		}

		@Override
		public List<OutputPort<I, O, E>> getOutputPorts() {
			return outputs.stream().<OutputPort<I, O, E>>map(OutputView::new).toList();
		}

		@Override
		public List<ErrorPort<I, O, E>> getErrorPorts() {
			return errors.stream().<ErrorPort<I, O, E>>map(ErrorView::new).toList();
		}

		private abstract static class PortView<T, P extends Port<T>> implements Port<T> {

			final P port;

			PortView(P port) {
				this.port = port;
			}

			@Override
			public Type getType() {
				return port.getType();
			}

			@Override
			public String getName() {
				return port.getName();
			}

			@Override
			public int getLowerBound() {
				return port.getLowerBound();
			}

			@Override
			public int getUpperBound() {
				return port.getUpperBound();
			}

		}

		private final class InputView extends PortView<I, InputPort<I, O, E>> implements InputPort<I, O, E> {

			InputView(InputPort<I, O, E> port) {
				super(port);
			}

			@Override
			public Operator<I, O, E> bind(Publisher<? extends List<? extends I>> publisher) {
				port.bind(publisher);
				return withoutInput(port);
			}

			@Override
			public <B extends Supplier<? extends List<? extends I>> & Publisher<?>> Operator<I, O, E> follow(B binding) {
				port.follow(binding);
				return withoutInput(port);
			}

		}

		private final class OutputView extends PortView<O, OutputPort<I, O, E>> implements OutputPort<I, O, E> {

			OutputView(OutputPort<I, O, E> port) {
				super(port);
			}

			@Override
			public void subscribe(Subscriber<? super List<O>> subscriber) {
				port.subscribe(subscriber);
			}

			@Override
			public Operator<I, O, E> connect(Predicate<? super Publisher<? extends List<? extends O>>> subscriber) {
				return port.connect(subscriber) == operator ? operator : withoutOutput(port);
			}

		}

		private final class ErrorView extends PortView<E, ErrorPort<I, O, E>> implements ErrorPort<I, O, E> {

			ErrorView(ErrorPort<I, O, E> port) {
				super(port);
			}

			@Override
			public void subscribe(Subscriber<? super List<E>> subscriber) {
				port.subscribe(subscriber);
			}

			@Override
			public Operator<I, O, E> connect(Predicate<? super Publisher<? extends List<? extends E>>> subscriber) {
				return port.connect(subscriber) == operator ? operator : withoutError(port);
			}

		}

	}

	/**
	 * A minimal scalar binding of a sequence of one, for a single thread: a publisher that also
	 * supplies its current value. It delivers the value at subscription, then each new value,
	 * coalesced to the latest when a subscriber has no demand.
	 */
	static final class Value<T> implements Publisher<List<T>>, Supplier<List<T>> {

		private List<T> value;
		private final List<Slot> slots = new ArrayList<>();

		Value(T initial) {
			value = List.of(initial);
		}

		@Override
		public List<T> get() {
			return value;
		}

		void set(T newValue) {
			value = List.of(newValue);
			List.copyOf(slots).forEach(Slot::changed);
		}

		void close() {
			List<Slot> closing = List.copyOf(slots);
			slots.clear();
			closing.forEach(slot -> slot.subscriber.onComplete());
		}

		@Override
		public void subscribe(Subscriber<? super List<T>> subscriber) {
			Slot slot = new Slot(subscriber);
			slots.add(slot);
			subscriber.onSubscribe(slot);
		}

		private final class Slot implements Subscription {

			final Subscriber<? super List<T>> subscriber;
			private long requested;
			private boolean pending = true; // The value at subscription

			Slot(Subscriber<? super List<T>> subscriber) {
				this.subscriber = subscriber;
			}

			void changed() {
				pending = true;
				drain();
			}

			@Override
			public void request(long n) {
				if (n <= 0) {
					cancel();
					subscriber.onError(new IllegalArgumentException("Rule 3.9: request must be positive, was " + n));
					return;
				}
				requested = requested + n < 0 ? Long.MAX_VALUE : requested + n;
				drain();
			}

			@Override
			public void cancel() {
				slots.remove(this);
				pending = false;
			}

			private void drain() {
				if (pending && requested > 0) {
					pending = false;
					if (requested != Long.MAX_VALUE) {
						--requested;
					}
					subscriber.onNext(value);
				}
			}

		}

	}

	/**
	 * Takes every port it is offered, subscribes at once, and records the items.
	 */
	static final class Recorder implements Subscriber<List<?>>, Predicate<Publisher<? extends List<?>>> {

		final List<List<?>> items = new ArrayList<>();
		boolean completed;

		@Override
		public boolean test(Publisher<? extends List<?>> publisher) {
			publisher.subscribe(this);
			return true;
		}

		@Override
		public void onSubscribe(Subscription subscription) {
			subscription.request(Long.MAX_VALUE);
		}

		@Override
		public void onNext(List<?> item) {
			items.add(item);
		}

		@Override
		public void onError(Throwable throwable) {
			throw new AssertionError("The wiring failed", throwable);
		}

		@Override
		public void onComplete() {
			completed = true;
		}

	}

}
