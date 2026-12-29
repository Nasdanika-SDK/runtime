package org.nasdanika.sdk.runtime.tests.jvm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.sql.DataSource;

import org.eclipse.emf.cdo.common.branch.CDOBranchPoint;
import org.eclipse.emf.cdo.common.commit.CDOCommitInfo;
import org.eclipse.emf.cdo.common.model.CDOPackageInfo;
import org.eclipse.emf.cdo.server.IRepository;
import org.eclipse.emf.cdo.server.StoreThreadLocal;
import org.eclipse.emf.cdo.server.db.IDBStore;
import org.eclipse.emf.cdo.server.db.mapping.IMappingStrategy;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.net4j.db.ddl.IDBTable;
import org.nasdanika.sdk.runtime.common.NasdanikaException;

/**
 * Counts what is in a repository, with SQL, because CDO has no call for it and loading everything to
 * count it is what a repository is there to avoid. It works in the process of the server. A class has
 * a table, and a row in it is a revision: one state of one object, on one branch, from one commit to
 * the next.
 */
public final class Statistics {

	/**
	 * @param objects That have ever been there
	 * @param revisions The states they have been in
	 */
	public record Total(long objects, long revisions) {

		Total plus(Total other) {
			return new Total(objects + other.objects, revisions + other.revisions);
		}

	}

	/** What a commit did to objects. */
	public record Changes(long added, long changed, long removed) {

		public long sum() {
			return added + changed + removed;
		}

		Changes plus(Changes other) {
			return new Changes(added + other.added, changed + other.changed, removed + other.removed);
		}

	}

	@FunctionalInterface
	private interface Query<T> {

		/** @return Null to leave the class out */
		T run(Connection connection, String table) throws SQLException;

	}

	private static final String OBJECTS = "\"cdo_objects\"";

	private final IRepository repository;
	private final DataSource dataSource;

	Statistics(IRepository repository, DataSource dataSource) {
		this.repository = repository;
		this.dataSource = dataSource;
	}

	/** By the name of a class, everything there has ever been. */
	public Map<String, Total> total() {
		return byClass((connection, table) -> {
			try (PreparedStatement statement = connection.prepareStatement(
					"SELECT COUNT(DISTINCT \"cdo_id\"), COUNT(*) FROM " + table + " WHERE \"cdo_version\" > 0"); ResultSet result = statement.executeQuery()) {
				result.next();
				return result.getLong(1) == 0 ? null : new Total(result.getLong(1), result.getLong(2));
			}
		});
	}

	/**
	 * By the name of a class, the objects of a branch at a time. A branch begins with what its base had,
	 * and has rows only for what is different on it, so the bases are asked too, about the objects that
	 * the branch itself knows nothing of.
	 */
	public Map<String, Long> objects(CDOBranchPoint point) {
		List<CDOBranchPoint> points = new ArrayList<>();
		for (CDOBranchPoint at = point; at.getBranch() != null; at = at.getBranch().getBase()) {
			points.add(at);
		}
		return byClass((connection, table) -> {
			long count = 0;
			for (int i = 0; i < points.size(); ++i) {
				count += count(connection, table, points.subList(0, i + 1));
			}
			return count == 0 ? null : count;
		});
	}

	private static long count(Connection connection, String table, List<CDOBranchPoint> points)
			throws SQLException {
		StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM " + table + " r"
				+ " WHERE r.\"cdo_version\" > 0 AND r.\"cdo_branch\" = ? AND r.\"cdo_created\" <= ?"
				+ " AND (r.\"cdo_revised\" = 0 OR r.\"cdo_revised\" >= ?)");
		for (int i = 1; i < points.size(); ++i) {
			sql.append(" AND NOT EXISTS (SELECT 1 FROM " + table + " o"
					+ " WHERE o.\"cdo_id\" = r.\"cdo_id\" AND o.\"cdo_branch\" = ?"
					+ " AND o.\"cdo_created\" <= ?)");
		}
		try (PreparedStatement statement = connection.prepareStatement(sql.toString())) {
			int parameter = 0;
			CDOBranchPoint last = points.getLast();
			statement.setInt(++parameter, last.getBranch().getID());
			statement.setLong(++parameter, time(last));
			statement.setLong(++parameter, time(last));
			for (CDOBranchPoint point: points.subList(0, points.size() - 1)) {
				statement.setInt(++parameter, point.getBranch().getID());
				statement.setLong(++parameter, time(point));
			}
			try (ResultSet result = statement.executeQuery()) {
				result.next();
				return result.getLong(1);
			}
		}
	}

	/** CDO's now is zero, which is before everything. */
	private static long time(CDOBranchPoint point) {
		return point.getTimeStamp() == CDOBranchPoint.UNSPECIFIED_DATE ? Long.MAX_VALUE : point.getTimeStamp();
	}

	/** By the name of a class, what a commit did. */
	public Map<String, Changes> changes(CDOCommitInfo commit) {
		return byClass((connection, table) -> {
			try (PreparedStatement statement = connection.prepareStatement("SELECT"
					+ " COUNT(CASE WHEN r.\"cdo_version\" > 0 AND o.\"cdo_created\" = r.\"cdo_created\" THEN 1 END),"
					+ " COUNT(CASE WHEN r.\"cdo_version\" > 0 AND o.\"cdo_created\" <> r.\"cdo_created\" THEN 1 END),"
					+ " COUNT(CASE WHEN r.\"cdo_version\" < 0 THEN 1 END)"
					+ " FROM " + table + " r JOIN " + OBJECTS + " o ON o.\"cdo_id\" = r.\"cdo_id\""
					+ " WHERE r.\"cdo_created\" = ? AND r.\"cdo_branch\" = ?")) {
				statement.setLong(1, commit.getTimeStamp());
				statement.setInt(2, commit.getBranch().getID());
				try (ResultSet result = statement.executeQuery()) {
					result.next();
					Changes changes = new Changes(result.getLong(1), result.getLong(2), result.getLong(3));
					return changes.sum() == 0 ? null : changes;
				}
			}
		});
	}

	private <T> Map<String, T> byClass(Query<T> query) {
		Map<String, T> ret = new TreeMap<>();
		IDBStore store = (IDBStore) repository.getStore();
		IMappingStrategy mapping = store.getMappingStrategy();
		StoreThreadLocal.setAccessor(store.getReader(null)); // The mapping looks its tables up with it
		try (Connection connection = dataSource.getConnection()) {
			for (Object value: repository.getPackageRegistry().getPackageInfos()) {
				EPackage ePackage = ((CDOPackageInfo) value).getEPackage();
				for (Object classifier: ePackage.getEClassifiers()) {
					if (classifier instanceof EClass eClass && !eClass.isAbstract() && !eClass.isInterface()) {
						IDBTable table = mapping.getClassMapping(eClass).getDBTables().getFirst();
						T result = table == null ? null : query.run(connection, '"' + table.getName() + '"');
						if (result != null) {
							ret.put(eClass.getName(), result);
						}
					}
				}
			}
			return ret;
		} catch (SQLException e) {
			throw new NasdanikaException(e);
		} finally {
			StoreThreadLocal.release();
		}
	}

}
