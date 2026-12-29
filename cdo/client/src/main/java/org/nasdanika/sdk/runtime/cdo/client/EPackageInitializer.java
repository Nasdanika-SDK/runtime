package org.nasdanika.sdk.runtime.cdo.client;

import java.util.List;
import java.util.ServiceLoader;

import org.eclipse.emf.cdo.session.CDOSession;
import org.eclipse.emf.ecore.EPackage;

/**
 * Registers packages with a session, so that it creates objects of the generated classes. Without it
 * a session that finds objects of a package in the repository makes dynamic objects of them.
 *
 * <p>
 * Registering does not send anything. A package goes to the repository with the first commit that has
 * an object of it.
 */
public class EPackageInitializer implements CDOSessionInitializer {

	private final Iterable<? extends EPackage> packages;

	/**
	 * With the packages that the installed modules provide as services, the same that the runtime
	 * registers with its resource sets.
	 */
	public EPackageInitializer() {
		this(ServiceLoader.load(EPackage.class));
	}

	public EPackageInitializer(EPackage... packages) {
		this(List.of(packages));
	}

	public EPackageInitializer(Iterable<? extends EPackage> packages) {
		this.packages = packages;
	}

	@Override
	public void initialize(CDOSession session) {
		for (EPackage ePackage: packages) {
			session.getPackageRegistry().putEPackage(ePackage);
		}
	}

}
