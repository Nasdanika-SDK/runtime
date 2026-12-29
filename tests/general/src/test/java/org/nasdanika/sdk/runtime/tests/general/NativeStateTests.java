package org.nasdanika.sdk.runtime.tests.general;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.function.Supplier;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EcoreFactory;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.emf.ecore.impl.EFactoryImpl;
import org.eclipse.emf.ecore.impl.EPackageImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.internal.cdo.CDOObjectImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.nasdanika.sdk.runtime.common.NasdanikaResourceSet;
import org.nasdanika.sdk.runtime.common.services.ResourceSetContributor;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

/**
 * Objects of the runtime's models hold their data where a CDO repository stores it, and a package
 * whose objects do not is refused.
 */
class NativeStateTests {

	/** What the generator makes by default for a class that extends one of the runtime's. */
	static class FieldBook extends CDOObjectImpl {

		protected static final String TITLE_EDEFAULT = null;
		protected String title = TITLE_EDEFAULT;

	}

	/** With dynamic feature delegation. */
	static class DynamicBook extends CDOObjectImpl {

		protected static final String TITLE_EDEFAULT = null;

	}

	/** By default for a class that does not extend one of the runtime's: CDO uses an adapter. */
	static class PlainBook extends MinimalEObjectImpl.Container {

		protected String title;

	}

	/** Books: elements with names of the runtime's model, and with titles. */
	static abstract class Books extends EPackageImpl {

		Books(Supplier<EObject> implementation) {
			setName("books");
			setNsPrefix("books");
			setNsURI("https://example.org/books");
			EClass book = EcoreFactory.eINSTANCE.createEClass();
			book.setName("Book");
			book.getESuperTypes().add(BasePackage.Literals.NAMED_ELEMENT);
			var title = EcoreFactory.eINSTANCE.createEAttribute();
			title.setName("title");
			title.setEType(EcorePackage.Literals.ESTRING);
			book.getEStructuralFeatures().add(title);
			getEClassifiers().add(book);
			setEFactoryInstance(new EFactoryImpl() {

				@Override
				public EObject create(EClass eClass) {
					return implementation.get();
				}

			});
		}

	}

	public static class FieldBooks extends Books {

		public FieldBooks() {
			super(FieldBook::new);
		}

	}

	public static class DynamicBooks extends Books {

		public DynamicBooks() {
			super(DynamicBook::new);
		}

	}

	public static class PlainBooks extends Books {

		public PlainBooks() {
			super(PlainBook::new);
		}

	}

	/**
	 * A resource set with a package that a jar on the class path contributes. The loader defines the
	 * classes of this test again, because services in META-INF are only those of unnamed modules.
	 */
	private static ResourceSet configured(Path directory, Class<? extends Books> books) throws IOException {
		String services = "META-INF/services/" + EPackage.class.getName();
		Path service = Files.writeString(directory.resolve("services"), books.getName());
		ClassLoader loader = new ClassLoader(NativeStateTests.class.getClassLoader()) {

			@Override
			protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
				if (!name.startsWith(NativeStateTests.class.getName())) {
					return super.loadClass(name, resolve);
				}
				Class<?> loaded = findLoadedClass(name);
				if (loaded != null) {
					return loaded;
				}
				try (InputStream in = NativeStateTests.class.getResourceAsStream(name.substring(name.lastIndexOf('.') + 1) + ".class")) {
					byte[] bytes = in.readAllBytes();
					return defineClass(name, bytes, 0, bytes.length);
				} catch (IOException e) {
					throw new ClassNotFoundException(name, e);
				}
			}

			@Override
			public Enumeration<URL> getResources(String name) throws IOException {
				return name.equals(services)
						? Collections.enumeration(List.of(service.toUri().toURL()))
						: Collections.emptyEnumeration();
			}

		};
		ResourceSet resourceSet = new ResourceSetImpl();
		ResourceSetContributor.configure(resourceSet, loader);
		return resourceSet;
	}

	@Test
	void aPackageThatWouldLoseDataIsRefused(@TempDir Path directory) {
		assertThatThrownBy(() -> configured(directory, FieldBooks.class))
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessageContaining("https://example.org/books")
				.hasMessageContaining("title of Book")
				.hasMessageContaining("featureDelegation=\"Dynamic\"")
				.hasMessageContaining("rootExtendsClass=\"org.eclipse.emf.internal.cdo.CDOObjectImpl\"");
	}

	@Test
	void otherPackagesAreRegistered(@TempDir Path directory) throws IOException {
		assertThat(configured(directory, DynamicBooks.class).getPackageRegistry()).containsKey("https://example.org/books");
		assertThat(configured(directory, PlainBooks.class).getPackageRegistry()).containsKey("https://example.org/books");
	}

	@Test
	void theModelsAreNative() {
		int classes = 0;
		for (Object value : NasdanikaResourceSet.createAndConfigure().getPackageRegistry().values()) {
			if (value instanceof EPackage ePackage && ePackage.getNsURI().startsWith("https://runtime.sdk.nasdanika.org/")) {
				for (EClassifier eClassifier : ePackage.getEClassifiers()) {
					if (eClassifier instanceof EClass eClass && !eClass.isAbstract() && !eClass.isInterface()) {
						assertThat(ePackage.getEFactoryInstance().create(eClass)).as(eClass.getName()).isInstanceOf(CDOObjectImpl.class);
						++classes;
					}
				}
			}
		}
		assertThat(classes).isGreaterThan(150);
	}

}
