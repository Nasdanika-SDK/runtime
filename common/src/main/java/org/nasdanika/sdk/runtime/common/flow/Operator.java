package org.nasdanika.sdk.runtime.common.flow;

import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.Flow;
import java.util.concurrent.Flow.Publisher;
import java.util.function.Predicate;

// TODO - Operator and ports shall extend "Described" interface (to create) to get descriptions in different formats (e.g. plain text, HTML, Markdown, Asciidoc.)

/**
 * A unit of processing with any number of inputs, outputs and errors. It generalizes the
 * input/output/error shape that programs have had for more than half a century: standard input,
 * output and error of a process, parameters, return value and exceptions of a function.
 *
 * <h2>Ports</h2>
 *
 * Inputs, outputs and errors are ports. A port is addressed the way programming languages address
 * their equivalents:
 * <ul>
 * <li>by {@linkplain Port#getName() name}, as named parameters are;</li>
 * <li>by position in its list, as Java method parameters are;</li>
 * <li>by {@linkplain Port#getType() type}, as Java {@code catch} clauses match exceptions.</li>
 * </ul>
 * The type parameters are the base types of each kind of port; a port's own type is a subtype of
 * its base type, so an operator with differently typed inputs declares their common supertype.
 *
 * <h2>Every value is a sequence</h2>
 *
 * An item on a port is a {@link List} of values, and one value is a list of one, as an item is a
 * sequence of one in XPath 2.0. A port is a typed element, as a feature or a parameter is in
 * Ecore: its {@linkplain Port#getType() type} is the type of the values, and its
 * {@linkplain Port#getLowerBound() lower} and {@linkplain Port#getUpperBound() upper} bounds say
 * how many values an item holds. A port of one value has both bounds 1.
 *
 * <p>
 * An empty list is a production with no values. An operation that returns nothing publishes one
 * for each invocation to say that it is done, as {@code CompletionStage<Void>} does. Done is an
 * item and not the end of the stream: the operator serves the next invocation.
 *
 * <h2>Retention</h2>
 *
 * What an input holds is assembled ahead of the port, by a mapper that receives items and keeps
 * a window of their values. The port's bounds are its readiness and its capacity: the input is
 * ready when it holds as many values as the lower bound, and it holds at most as many as the upper
 * bound. A window by time or by another distance, or an order other than the oldest first, is a
 * mapper of its own, written for the connection that reaches the port. A mapper can itself be an
 * operator, with an output for the values it evicted, so that they are not dropped silently.
 *
 * <p>
 * The form an input takes is a {@link Binding}: a publisher that also supplies the sequence it
 * holds now, delivers an item at subscription, and coalesces its items, so an input that follows
 * it never sees a backlog. An operator reads the sequence when it fires. A {@link ListBinding} is
 * the form for an input that consumes: its value is a {@link ReactiveList}, an operator with an
 * effect consumes what it used by removing it from the list, and the mapper, which follows the
 * list, sees the removal. An operator that only computes reads, and leaves the values for the next
 * firing. An input port {@linkplain InputPort#follow(Binding) follows} a binding, and
 * {@linkplain InputPort#bind(Publisher) binding} it to a publisher that turns out to be a binding
 * does the same.
 *
 * <h2>Outputs as a discriminated union</h2>
 *
 * Several output ports are alternatives: the operator emits each result on the port it belongs
 * to, and a consumer subscribes to the alternatives it handles. This maps directly onto a diagram,
 * where a node has several outgoing connections.
 *
 * <h2>Errors</h2>
 *
 * An error port publishes errors as items. They are business as usual, such as a failed
 * validation or insufficient funds: the operator reports the error and goes on to the next input.
 * This is different from {@link Flow.Subscriber#onError(Throwable)} on a port's subscriber, which
 * ends the stream and means the wiring failed.
 *
 * <h2>Completion</h2>
 *
 * An output or error port completes when the operator can make no more productions on it. When
 * that is depends on the operator: one that accumulates or joins inputs before it produces
 * decides it internally. An input whose publisher completed keeps what it holds, and can still
 * take part in a firing while it holds enough for its lower bound.
 *
 * <h2>Demand</h2>
 *
 * Because outputs are alternatives, an operator only knows which output an input leads to once it
 * has the input, and a result for an output nobody connected has nowhere to go. An operator
 * settles this in one of three ways, from the simplest to the most general:
 * <ul>
 * <li>It relies on the wiring logic to connect every output and error port before processing
 * starts.</li>
 * <li>It is also a {@link org.nasdanika.sdk.runtime.common.Component Component}: ports are bound
 * and connected first, and nothing flows until
 * {@link org.nasdanika.sdk.runtime.common.Component#start() start()}, as with JMS
 * {@code Connection.start()}. The operator subscribes to its inputs there and checks that its
 * ports are connected.</li>
 * <li>It subscribes to an input only when an output that needs it is demanded. A cook that makes
 * fried eggs, omelets and milk shakes subscribes to eggs when somebody wants fried eggs, and to
 * milk when somebody wants a milk shake. If the first milk arrives and nobody wants omelets, the
 * milk would also go into omelets nobody eats: the cook fails with
 * {@link Flow.Subscriber#onError(Throwable) onError} to the subscribers of the outputs that milk
 * feeds.</li>
 * </ul>
 * In the third way the check is made on the first item, not when a port is connected. Ports are
 * connected one at a time, so at the moment somebody connects to milk shakes the connection to
 * omelets may still be on its way; failing then would make the pair impossible to connect.
 *
 * <p>
 * The first two ways are special cases of the third: every output is treated as demanded, and the
 * check is made once, before any item flows. Otherwise subscriptions, not
 * {@code Component}, manage an operator's lifecycle.
 *
 * <p>
 * An input that consumes requests as many items as its upper bound, then one more for each value
 * it consumed or evicted, so the order in which values reach it is the publisher's. An input that
 * only reads keeps the newest values and requests without limit.
 *
 * <h2>Progressive binding</h2>
 *
 * {@link InputPort#bind(Publisher)}, {@link OutputPort#connect(Predicate)} and
 * {@link ErrorPort#connect(Predicate)} return a view of the operator that no longer lists the
 * port, so the ports can be bound one after another, and position 0 of each view is the next port
 * still unbound, as in partial application. A binding takes effect on the operator itself; a view
 * only narrows the lists, and the port it dropped can still be bound again.
 *
 * <p>
 * Operators are connected through ports alone: an output port is a {@link Publisher} of the same
 * lists an input port is bound to, so binding an input port of one operator to an output port of
 * another wires them.
 *
 * <h2>Contract and wiring</h2>
 *
 * This interface is a contract. What happens to items on output and error ports that nobody
 * connected is decided by the wiring logic built on top of it, which may, for example, turn them
 * into exceptions, so that nothing is dropped silently.
 *
 * @param <I> Base type of the values of the input ports.
 * @param <O> Base type of the values of the output ports.
 * @param <E> Base type of the values of the error ports.
 */
public interface Operator<I, O, E> {

	/**
	 * An input, output or error of an operator.
	 *
	 * @param <T> Base type of the values going through the port. An item is a list of them.
	 */
	interface Port<T> {

		/**
		 * The upper bound of a port whose items may hold any number of values, as
		 * {@code ETypedElement.UNBOUNDED_MULTIPLICITY} is in Ecore.
		 */
		int UNBOUNDED = -1;

		/**
		 * @return Full generic type of the values going through this port: {@code T} or a subtype.
		 * It is the type of the values, not of the lists that carry them, as {@code eType} is kept
		 * apart from the bounds in Ecore. Used to match ports by type and to check that a binding
		 * fits.
		 */
		Type getType();

		/**
		 * @return Name of this port, unique among the operator's ports of the same kind, or null if
		 * the port is addressed only by position and type.
		 */
		String getName();

		/**
		 * @return The fewest values the port works with, 0 or more. For an input port it is when
		 * the input is ready: the operator does not fire with fewer. For an output or error port
		 * it is the fewest values in one production, 0 for one that may say only that it is done.
		 */
		int getLowerBound();

		/**
		 * @return The most values the port works with, at least the lower bound and at least 1, or
		 * {@link #UNBOUNDED}. For an input port it is how many values the input holds. For an
		 * output or error port it is the most values in one production.
		 */
		int getUpperBound();

	}

	/**
	 * A port through which the operator receives items.
	 *
	 * @param <I> Base input type of the operator, and the type of this port.
	 * @param <O> Base output type of the operator.
	 * @param <E> Base error type of the operator.
	 */
	interface InputPort<I, O, E> extends Port<I> {

		/**
		 * Binds this port to a publisher: the operator subscribes to it and receives its items
		 * through this port. A port may be bound to several publishers, whose items it receives
		 * merged: for example, every assignment to a variable publishes to the variable's input
		 * port.
		 *
		 * <p>
		 * A publisher that is also a {@link Binding} is recognized when the program runs, and the
		 * port {@linkplain #follow(Binding) follows} it: it is used as it is, and it must supply a
		 * {@code List} of values of this port. A publisher that is not a binding is wrapped in a
		 * mapper that follows from the bounds: it keeps the newest values, as many as the upper
		 * bound. The operator, or the wiring logic before it, does the wrapping.
		 *
		 * @param publisher Source of items. An output or error port of another operator is a
		 * publisher, which is how operators are connected.
		 * @return A view of the operator without this port among its input ports.
		 */
		Operator<I, O, E> bind(Publisher<? extends List<? extends I>> publisher);

		/**
		 * Binds this port to a binding, checked when the program is compiled: a publisher that
		 * supplies the sequence the input holds now. The operator reads the sequence from
		 * {@link Binding#get()} when it fires, and takes the binding's items only as notice that
		 * the sequence changed, so their type does not matter. A {@link ListBinding}, whose items
		 * are batches of changes, is followed as a {@link ScalarBinding} of a sequence is.
		 *
		 * <p>
		 * It is not an overload of {@link #bind(Publisher)}: a binding whose items are lists of
		 * values fits both, and Java would find neither more specific.
		 *
		 * <p>
		 * The port does not own the binding and does not close it. When the binding ends, the
		 * input keeps the sequence it supplies last, as an input whose publisher completed does.
		 *
		 * @param binding The binding, which the port uses as it is and does not wrap.
		 * @return A view of the operator without this port among its input ports.
		 */
		Operator<I, O, E> follow(Binding<? extends List<? extends I>, ?> binding);

	}

	/**
	 * @return Ports through which the operator receives items, in positional order.
	 */
	List<InputPort<I, O, E>> getInputPorts();

	/**
	 * A port on which the operator publishes results. Each output port is one alternative of the
	 * operator's results.
	 *
	 * @param <I> Base input type of the operator.
	 * @param <O> Base output type of the operator, and the type of this port.
	 * @param <E> Base error type of the operator.
	 */
	interface OutputPort<I, O, E> extends Port<O>, Publisher<List<O>> {

		/**
		 * Offers this port to a consumer, which decides whether to take it and when to subscribe
		 * to it.
		 *
		 * @param subscriber Receives this port as a publisher and returns true if it takes it.
		 * Taking the port does not mean having subscribed to it: subscription may come later. For
		 * example, a binary operator might subscribe to its second operand only after the first
		 * has emitted an item. A port may be offered to several consumers. The consumer sees a
		 * publisher of lists of {@code O} or of a subtype, which is what
		 * {@link InputPort#bind(Publisher)} of an input port of {@code O} or of a supertype takes.
		 * @return A view of the operator without this port among its output ports if the consumer
		 * took the port; otherwise the operator this port belongs to, not a view of it.
		 */
		Operator<I, O, E> connect(Predicate<? super Publisher<? extends List<? extends O>>> subscriber);

	}

	/**
	 * @return Ports on which the operator publishes results, in positional order.
	 */
	List<OutputPort<I, O, E>> getOutputPorts();

	/**
	 * A port on which the operator publishes errors as items, without ending its streams.
	 *
	 * @param <I> Base input type of the operator.
	 * @param <O> Base output type of the operator.
	 * @param <E> Base error type of the operator, and the type of this port.
	 */
	interface ErrorPort<I, O, E> extends Port<E>, Publisher<List<E>> {

		/**
		 * Offers this port to a consumer, which decides whether to take it and when to subscribe
		 * to it, as {@link OutputPort#connect(Predicate)} does.
		 *
		 * @param subscriber Receives this port as a publisher and returns true if it takes it.
		 * @return A view of the operator without this port among its error ports if the consumer
		 * took the port; otherwise the operator this port belongs to, not a view of it.
		 */
		Operator<I, O, E> connect(Predicate<? super Publisher<? extends List<? extends E>>> subscriber);

	}

	/**
	 * @return Ports on which the operator publishes errors, in positional order.
	 */
	List<ErrorPort<I, O, E>> getErrorPorts();

	// TODO - syntactic sugar default methods to bind and connect ports by name, e.g. bindInputPort(String portName, Publisher<? extends I> publisher), type, position.
	// Also to bind and connect groups of ports. e.g. Map<String, ...>, Map<Type, ...>, offset and varag to bind/connect by position.
	// somewhat similar to Nasdanika Invocable.

}
