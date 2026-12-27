package org.nasdanika.sdk.runtime.tests.work;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import org.nasdanika.sdk.runtime.models.core.base.Documented;
import org.nasdanika.sdk.runtime.models.core.base.Marker;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.flow.AbstractActivity;
import org.nasdanika.sdk.runtime.models.core.flow.Activity;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.flow.Port;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.util.WorkSupport;
import org.nasdanika.sdk.runtime.widget.ItemList;
import org.nasdanika.sdk.runtime.widget.Kinds;
import org.nasdanika.sdk.runtime.widget.Section;
import org.nasdanika.sdk.runtime.widget.Table;
import org.nasdanika.sdk.runtime.widget.Text;
import org.nasdanika.sdk.runtime.widget.Widget;

/**
 * A flow as one document, for somebody who follows it, or who says what is wrong with it: what is
 * still to be confirmed, who takes part, and the steps, each with what it takes, what comes out of it,
 * and where it comes from. The view of a step in {@link WorkViews} is for looking around, and this is
 * for reading from the first page to the last.
 *
 * @param <C> The type of the context the document renders into
 */
public final class FlowDocument<C> {

	private final Text<C> text;
	private final Section<C> section;
	private final ItemList<C> list;
	private final Table<C> table;

	public FlowDocument(Kinds<C> kinds) {
		text = kinds.require(Text.class);
		section = kinds.require(Section.class);
		list = kinds.require(ItemList.class);
		table = kinds.require(Table.class);
	}

	/** The document of a flow. */
	public Widget<?, C> document(Flow flow) {
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(flow, body);
		List<Activity> questions = new ArrayList<>();
		steps(flow, questions);
		questions.removeIf(step -> step.getAttributes().get(ReleaseFlow.QUESTION) == null);
		if (!questions.isEmpty()) {
			body.add(section.section(text.text("To confirm"), List.of(table(questions, Map.of(
					"Step", Activity::getName,
					"Question", step -> step.getAttributes().get(ReleaseFlow.QUESTION)), "Step", "Question"))));
		}
		body.add(section.section(text.text("Who takes part"), List.of(table(flow.getActors(), Map.of(
				"Position", FlowDocument::name,
				"", actor -> text(((Documented) actor).getDocumentationText())), "Position", ""))));
		body.add(section.section(text.text("The phases"), List.of(steps(flow))));
		for (AbstractActivity activity: flow.getActivities()) {
			body.add(step(FlowSupport.resolve(activity), activity));
		}
		return section.section(text.text(flow.getName()), body);
	}

	private Widget<?, C> step(Activity step, AbstractActivity element) {
		List<Widget<?, C>> body = new ArrayList<>();
		documentation(step, body);
		List<Widget<?, C>> facts = new ArrayList<>();
		if (step instanceof Flow flow) {
			body.add(steps(flow));
			flow.getActivities().forEach(activity -> body.add(step(FlowSupport.resolve(activity), activity)));
		} else {
			facts.add(text.text("Kind: " + WorkViews.kinds(step)));
			facts.add(text.text("Who: " + who(step)));
			if (!step.getInputs().isEmpty()) {
				facts.add(text.text("Needs: " + String.join(", ", step.getInputs().stream().map(FlowDocument::port).toList())));
			}
			if (!step.getOutputs().isEmpty()) {
				facts.add(text.text("Gives: " + String.join(", or ", step.getOutputs().stream().map(FlowDocument::port).toList())));
			}
			facts.add(text.text("Then: " + next(element)));
			known(step).forEach(known -> facts.add(text.text(known)));
			body.add(list.list(false, facts));
		}
		return section.section(text.text(step.getName()), body);
	}

	/** What is known about a step besides the flow: its command, what is to be confirmed, where it comes from, and when it was last done. */
	static List<String> known(Activity step) {
		List<String> ret = new ArrayList<>();
		String command = step.getAttributes().get(ReleaseFlow.COMMAND);
		if (command != null) {
			ret.add("Command: " + command);
		}
		String question = step.getAttributes().get(ReleaseFlow.QUESTION);
		if (question != null) {
			ret.add("To confirm: " + question);
		}
		LocalDate last = null;
		for (Marker marker: step.getMarkers()) {
			ret.add("Source: " + marker.getLocation() + ". " + marker.getComment());
			LocalDate date = marker.getDate() == null ? null : marker.getDate().toInstant().atZone(ZoneOffset.UTC).toLocalDate();
			last = last == null || date != null && date.isAfter(last) ? date : last;
		}
		if (last != null) {
			ret.add("Last done: " + last);
		}
		return ret;
	}

	private static void steps(Flow flow, List<Activity> accumulator) {
		for (AbstractActivity element: flow.getActivities()) {
			Activity activity = FlowSupport.resolve(element);
			accumulator.add(activity);
			if (activity instanceof Flow inner) {
				steps(inner, accumulator);
			}
		}
	}

	private static String port(Port port) {
		return port.getName() + (port.getParts().isEmpty() ? "" : " (" + WorkViews.ports(port.getParts()) + ")") + (port.getLowerBound() == 0 ? ", if there is one" : "");
	}

	private Widget<?, C> steps(Flow flow) {
		return table(flow.getActivities(), Map.of(
				"Step", AbstractActivity::getName,
				"Kind", activity -> WorkViews.kinds(FlowSupport.resolve(activity)),
				"Then", FlowDocument::next), "Step", "Kind", "Then");
	}

	/** Where a step leads. That it leads to the end of its flow is said if it leads nowhere else. */
	private static String next(AbstractActivity step) {
		List<String> ret = new ArrayList<>(List.of(WorkViews.next(step).split("; ")));
		ret.removeIf(next -> next.isEmpty() || "done".equals(next));
		if (ret.stream().allMatch(next -> next.startsWith("if "))) {
			ret.addFirst("the end");
		}
		return String.join("; ", ret);
	}

	/** Who does a step, and who answers for it if somebody else does. */
	private static String who(Activity step) {
		List<String> responsible = new ArrayList<>(actors(step, "Responsible"));
		List<String> accountable = actors(step, "Accountable");
		if (responsible.removeAll(accountable)) {
			return String.join(", ", accountable) + (responsible.isEmpty() ? "" : ", with " + String.join(", ", responsible));
		}
		return String.join(", ", responsible) + ". " + String.join(", ", accountable) + " answers for it";
	}

	private static List<String> actors(Activity step, String role) {
		return WorkSupport.actors(step, role, null).stream().map(FlowDocument::name).toList();
	}

	private static String name(AbstractActor actor) {
		return actor instanceof Named named ? named.getName() : actor.getId();
	}

	private void documentation(Activity activity, List<Widget<?, C>> body) {
		String documentation = text(activity.getDocumentationText());
		if (!documentation.isEmpty()) {
			body.add(text.text(documentation));
		}
	}

	private static String text(String documentation) {
		return documentation == null ? "" : documentation.replaceAll("\\s+", " ").trim();
	}

	private <T> Widget<?, C> table(List<? extends T> rows, Map<String, Function<T, String>> cells, String... headers) {
		List<Table.Column<T, C>> columns = new ArrayList<>();
		for (String header: headers) {
			columns.add(new Table.Column<T, C>(text.text(header), row -> text.text(cells.get(header).apply(row)), 1));
		}
		return table.table(columns, Table.Rows.of(List.copyOf(rows)));
	}

}
