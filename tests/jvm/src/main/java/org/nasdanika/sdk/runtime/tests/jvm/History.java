package org.nasdanika.sdk.runtime.tests.jvm;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import org.eclipse.emf.cdo.CDOObject;
import org.eclipse.emf.cdo.common.branch.CDOBranch;
import org.eclipse.emf.cdo.common.branch.CDOBranchPoint;
import org.eclipse.emf.cdo.common.branch.CDOBranchVersion;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.common.id.CDOID;
import org.eclipse.emf.cdo.common.revision.CDORevision;
import org.eclipse.emf.cdo.common.revision.CDORevisionManager;
import org.eclipse.emf.cdo.common.revision.delta.CDOFeatureDelta;
import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.cdo.util.CDOUtil;
import org.eclipse.emf.cdo.util.ObjectNotFoundException;
import org.eclipse.emf.cdo.view.CDOView;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.nasdanika.sdk.runtime.models.jvm.JvmElement;

/**
 * The states an object has been in: when, by which commit, and what was different. A branch begins with
 * the state its base had, so the history of an object goes on there.
 */
public final class History {

	/**
	 * @param version Counts from one on every branch
	 * @param changes Compared with the state before, empty for the first one
	 */
	public record Revision(int version, CDOBranch branch, CDOCommitInfo commit, List<Change> changes) {}

	/**
	 * A feature that is different.
	 *
	 * @param removed The old value, or what is no longer in a list
	 * @param added The new value, or what a list has gained
	 */
	public record Change(EStructuralFeature feature, List<String> removed, List<String> added) {}

	private final Function<CDOBranchPoint, CDOView> views;

	/**
	 * @param views Opens a view, or has it, to find the names of what an object referred to
	 */
	public History(Function<CDOBranchPoint, CDOView> views) {
		this.views = views;
	}

	/** The last one first. */
	// tag::revisions[]
	public List<Revision> of(CDOObject object) {
		CDOSession session = object.cdoView().getSession();
		CDORevisionManager revisions = session.getRevisionManager();
		List<Revision> ret = new ArrayList<>();
		CDORevision revision = object.cdoRevision();
		while (revision != null) {
			CDORevision before = before(revisions, revision);
			CDOCommitInfo commit = session.getCommitInfoManager()
					.getCommitInfo(revision.getTimeStamp());
			ret.add(new Revision(revision.getVersion(), revision.getBranch(), commit,
					before == null ? List.of() : changes(before, revision)));
			revision = before;
		}
		return ret;
	}

	private static CDORevision before(CDORevisionManager revisions, CDORevision revision) {
		if (revision.getVersion() > CDOBranchVersion.FIRST_VERSION) {
			return revisions.request().getRevisionByVersion(revision.getID(), // <1>
					revision.getBranch().getVersion(revision.getVersion() - 1));
		}
		CDOBranchPoint base = revision.getBranch().getBase();
		return base.getBranch() == null ? null // <2>
				: revisions.request().getRevision(revision.getID(), base);
	}

	private List<Change> changes(CDORevision before, CDORevision after) {
		return after.compare(before).getFeatureDeltas().stream() // <3>
				.map(CDOFeatureDelta::getFeature)
				.map(feature -> change(feature, before, after))
				.toList();
	}
	// end::revisions[]

	private Change change(EStructuralFeature feature, CDORevision before, CDORevision after) {
		List<Object> removed = values(before, feature);
		List<Object> added = values(after, feature);
		List<Object> kept = new ArrayList<>(removed);
		removed.removeAll(added);
		added.removeAll(kept);
		return new Change(feature, labels(feature, removed, before), labels(feature, added, after));
	}

	private static List<Object> values(CDORevision revision, EStructuralFeature feature) {
		List<Object> ret = new ArrayList<>();
		if (feature.isMany()) {
			for (int i = 0; i < revision.data().size(feature); ++i) {
				ret.add(revision.data().get(feature, i));
			}
		} else {
			ret.add(revision.data().getValue(feature));
		}
		return ret;
	}

	/** An object is an identifier in a revision, and has a name in a view of the time. */
	private List<String> labels(EStructuralFeature feature, List<Object> values, CDORevision revision) {
		return values.stream().map(value -> switch (value) {
			case null -> "nothing";
			case CDOID id when id.isNull() -> "nothing";
			case CDOID id -> label(feature, id, revision);
			case Integer literal when feature.getEType() instanceof EEnum type -> type.getEEnumLiteral(literal).getLiteral();
			default -> value.toString();
		}).toList();
	}

	private String label(EStructuralFeature feature, CDOID id, CDORevision revision) {
		try {
			EObject target = CDOUtil.getEObject(views.apply(revision.getBranch().getPoint(revision.getTimeStamp())).getObject(id));
			return target instanceof JvmElement element && feature instanceof EReference reference && reference.isContainment()
					? Labels.of(element)
					: Labels.full(target);
		} catch (ObjectNotFoundException e) {
			return id.toString();
		}
	}

}
