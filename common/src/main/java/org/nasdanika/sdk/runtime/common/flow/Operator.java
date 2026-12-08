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
 * <h2>Outputs as a discriminated union</h2>
 *
 * Several output ports are alternatives: the operator emits each result on the port it belongs
 * to, and a consumer subscribes to the alternatives it handles. This maps directly onto a diagram,
 * where a node has several outgoing connections, and onto a TIBCO BusinessWorks 5 activity, whose
 * outgoing transitions carry conditions.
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
 * decides it internally.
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
 * <h2>Progressive binding</h2>
 *
 * {@link InputPort#bind(Publisher)}, {@link OutputPort#connect(Predicate)} and
 * {@link ErrorPort#connect(Predicate)} return a view of the operator that no longer lists the
 * port, so the ports can be bound one after another, and position 0 of each view is the next port
 * still unbound, as in partial application. A binding takes effect on the operator itself; a view
 * only narrows the lists, and the port it dropped can still be bound again.
 *
 * <p>
 * Operators are connected through ports alone: an output port is a {@link Publisher}, so binding
 * an input port of one operator to an output port of another wires them.
 *
 * <h2>Contract and wiring</h2>
 *
 * This interface is a contract. What happens to items on output and error ports that nobody
 * connected is decided by the wiring logic built on top of it, which may, for example, turn them
 * into exceptions, so that nothing is dropped silently.
 *
 * @param <I> Base type of the input ports.
 * @param <O> Base type of the output ports.
 * @param <E> Base type of the error ports.
 */
public interface Operator<I, O, E> {

	/**
	 * An input, output or error of an operator.
	 *
	 * @param <T> Base type of the items going through the port.
	 */
	interface Port<T> {

		/**
		 * @return Full generic type of the items going through this port: {@code T} or a subtype.
		 * Used to match ports by type and to check that a binding fits.
		 */
		Type getType();

		/**
		 * @return Name of this port, unique among the operator's ports of the same kind, or null if
		 * the port is addressed only by position and type.
		 */
		String getName();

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
		 * @param publisher Source of items. An output or error port of another operator is a
		 * publisher, which is how operators are connected.
		 * @return A view of the operator without this port among its input ports.
		 */
		Operator<I, O, E> bind(Publisher<? extends I> publisher);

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
	interface OutputPort<I, O, E> extends Port<O>, Publisher<O> {

		/**
		 * Offers this port to a consumer, which decides whether to take it and when to subscribe
		 * to it.
		 *
		 * @param subscriber Receives this port as a publisher and returns true if it takes it.
		 * Taking the port does not mean having subscribed to it: subscription may come later. For
		 * example, a binary operator might subscribe to its second operand only after the first
		 * has emitted an item. A port may be offered to several consumers.
		 * @return A view of the operator without this port among its output ports if the consumer
		 * took the port; otherwise the operator this port belongs to, not a view of it.
		 */
		Operator<I, O, E> connect(Predicate<? super Publisher<O>> subscriber);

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
	interface ErrorPort<I, O, E> extends Port<E>, Publisher<E> {

		/**
		 * Offers this port to a consumer, which decides whether to take it and when to subscribe
		 * to it, as {@link OutputPort#connect(Predicate)} does.
		 *
		 * @param subscriber Receives this port as a publisher and returns true if it takes it.
		 * @return A view of the operator without this port among its error ports if the consumer
		 * took the port; otherwise the operator this port belongs to, not a view of it.
		 */
		Operator<I, O, E> connect(Predicate<? super Publisher<E>> subscriber);

	}

	/**
	 * @return Ports on which the operator publishes errors, in positional order.
	 */
	List<ErrorPort<I, O, E>> getErrorPorts();

	// TODO - syntactic sugar default methods to bind and connect ports by name, e.g. bindInputPort(String portName, Publisher<? extends I> publisher), type, position.
	// Also to bind and connect groups of ports. e.g. Map<String, ...>, Map<Type, ...>, offset and varag to bind/connect by position.
	// somewhat similar to Nasdanika Invocable.

}
