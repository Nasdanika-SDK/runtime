package org.nasdanika.sdk.runtime.tests.work;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.NoSuchFileException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.models.core.Work;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.flow.Flow;
import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.ActorDomain;
import org.nasdanika.sdk.runtime.models.core.util.FlowSupport;
import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.WorkReference;
import org.nasdanika.sdk.runtime.volume.GenericVolume;

/**
 * A project as a read-only generic volume: its work breakdown structure as folders, work that has
 * no parts as files, its actors in a folder of their own, and the flow that it is made from, if it
 * is made from one, in another. The content at a path is the element of the model itself.
 *
 * <pre>
 * 8 Delivery                                      a phase
 * 8 Delivery/8.2 Claims service                   a work package
 * 8 Delivery/8.2 Claims service/8.2.1 Status of a claim   a task
 * Actors/Delivery teams/Portal team               an actor
 * Flow/B. Business architecture/Business vocabulary   a step of the flow the project is made from
 * </pre>
 *
 * The numbers are the codes of a work breakdown structure: where a work item is in the plan, and
 * not a part of its name. A reference to work, such as a work package in a release, is a link to it.
 */
public class WorkVolume implements GenericVolume<Object>, GenericVolume.Linked {

	/** The folder of the actors of the project. */
	public static final String ACTORS = "Actors";

	/** The folder of the flow that the project is made from. */
	public static final String FLOW = "Flow";

	/**
	 * A folder that is not an element of the model: the actors of a project.
	 *
	 * @param project The project
	 */
	public record Actors(Work project) {

	}

	private final Work project;

	public WorkVolume(Work project) {
		this.project = project;
	}

	public Work getProject() {
		return project;
	}

	@Override
	public Optional<Entry> stat(String path) {
		return find(path).map(content -> entry(path, content));
	}

	@Override
	public List<Entry> list(String directory) throws IOException {
		Object content = find(directory).orElseThrow(() -> new NoSuchFileException(directory));
		String prefix = ".".equals(directory) ? "" : directory + "/";
		List<Entry> ret = new ArrayList<>();
		children(content).forEach((label, child) -> ret.add(entry(prefix + label, child)));
		return ret;
	}

	@Override
	public Object content(String path) {
		return find(path).orElseThrow(() -> new UncheckedIOException(new NoSuchFileException(path)));
	}

	@Override
	public boolean caseSensitive() {
		return true;
	}

	@Override
	public <T> Optional<T> capability(Class<T> type) {
		return type.isInstance(this) && type == GenericVolume.Linked.class ? Optional.of(type.cast(this)) : Optional.empty();
	}

	/** The path of the work a reference leads to, as a link. */
	@Override
	public String readLink(String path) throws IOException {
		if (content(path) instanceof WorkReference reference && reference.getTarget() != null) {
			String target = path(reference.getTarget());
			if (target != null) {
				return target;
			}
		}
		throw new IOException("Not a link: " + path);
	}

	/** The path of work or of an actor of the project, or null if it is not in the tree. */
	public String path(EObject element) {
		if (element == project) {
			return ".";
		}
		if (element == null || element.eContainer() == null) {
			return null;
		}
		boolean top = element instanceof AbstractActor && element.eContainer() == project;
		String parent = top ? ACTORS : path(element.eContainer());
		if (parent == null) {
			return null;
		}
		for (Map.Entry<String, Object> child: children(top ? new Actors(project) : element.eContainer()).entrySet()) {
			if (child.getValue() == element) {
				return ".".equals(parent) ? child.getKey() : parent + "/" + child.getKey();
			}
		}
		return null;
	}

	/** The code of an element of a list of work: the positions of it and of what it is a part of, such as 8.2.1. Empty for the project. */
	public static String code(AbstractWork work) {
		if (!(work.eContainer() instanceof Work parent)) {
			return "";
		}
		String prefix = code(parent);
		return (prefix.isEmpty() ? "" : prefix + ".") + (parent.getWork().indexOf(work) + 1);
	}

	private static Entry entry(String path, Object content) {
		Entry.Kind kind = content instanceof WorkReference ? Entry.Kind.LINK
				: content instanceof Work work && !work.getWork().isEmpty() || content instanceof Actors
						|| content instanceof ActorDomain domain && !domain.getActors().isEmpty()
						|| content instanceof Flow flow && !flow.getActivities().isEmpty() ? Entry.Kind.DIRECTORY
				: Entry.Kind.FILE;
		return new Entry(path, kind, -1, null, null);
	}

	private Optional<Object> find(String path) {
		Object content = project;
		if (!".".equals(path)) {
			for (String segment: path.split("/")) {
				content = children(content).get(segment);
				if (content == null) {
					return Optional.empty();
				}
			}
		}
		return Optional.of(content);
	}

	/** What is in a folder, by label: the parts of work with their codes, and after those of the project its actors and its flow. */
	private Map<String, Object> children(Object content) {
		Map<String, Object> ret = new LinkedHashMap<>();
		switch (content) {
			case Work work -> {
				for (AbstractWork part: work.getWork()) {
					ret.put(segment(code(part) + " " + part.getName()), part);
				}
				if (work == project && !work.getActors().isEmpty()) {
					ret.put(ACTORS, new Actors(work));
				}
				if (work == project && work.getDefinition() != null) {
					ret.put(FLOW, FlowSupport.resolve(work.getDefinition()));
				}
			}
			case Actors actors -> actors(actors.project().getActors(), ret);
			case ActorDomain domain -> actors(domain.getActors(), ret);
			case Flow flow -> flow.getActivities().forEach(activity -> ret.put(segment(activity.getName()), activity));
			default -> { }
		}
		return ret;
	}

	private static void actors(List<AbstractActor> actors, Map<String, Object> children) {
		for (AbstractActor actor: actors) {
			children.put(segment(actor instanceof Named named ? named.getName() : actor.getId()), actor);
		}
	}

	/** A label as a segment of a path. */
	private static String segment(String label) {
		return label.replace('/', '-');
	}

}
