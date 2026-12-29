package org.nasdanika.sdk.runtime.tests.jvm;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.classfile.Attributes;
import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassModel;
import java.lang.classfile.FieldModel;
import java.lang.classfile.MethodModel;
import java.lang.classfile.attribute.ConstantValueAttribute;
import java.lang.classfile.attribute.InnerClassInfo;
import java.lang.classfile.attribute.MethodParameterInfo;
import java.lang.classfile.attribute.SignatureAttribute;
import java.lang.classfile.constantpool.ClassEntry;
import java.lang.constant.ClassDesc;
import java.lang.constant.MethodTypeDesc;
import java.lang.module.Configuration;
import java.lang.module.ModuleDescriptor;
import java.lang.module.ModuleFinder;
import java.lang.module.ModuleReader;
import java.lang.module.ModuleReference;
import java.lang.module.ResolvedModule;
import java.net.URI;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.nasdanika.sdk.runtime.common.Closeable;
import org.nasdanika.sdk.runtime.models.jvm.AccessLevel;
import org.nasdanika.sdk.runtime.models.jvm.DirectiveModifier;
import org.nasdanika.sdk.runtime.models.jvm.Exports;
import org.nasdanika.sdk.runtime.models.jvm.Field;
import org.nasdanika.sdk.runtime.models.jvm.JavaVirtualMachine;
import org.nasdanika.sdk.runtime.models.jvm.JvmFactory;
import org.nasdanika.sdk.runtime.models.jvm.Layer;
import org.nasdanika.sdk.runtime.models.jvm.Member;
import org.nasdanika.sdk.runtime.models.jvm.Method;
import org.nasdanika.sdk.runtime.models.jvm.Module;
import org.nasdanika.sdk.runtime.models.jvm.ModuleModifier;
import org.nasdanika.sdk.runtime.models.jvm.Opens;
import org.nasdanika.sdk.runtime.models.jvm.Package;
import org.nasdanika.sdk.runtime.models.jvm.Parameter;
import org.nasdanika.sdk.runtime.models.jvm.Provides;
import org.nasdanika.sdk.runtime.models.jvm.Requires;
import org.nasdanika.sdk.runtime.models.jvm.RequiresModifier;
import org.nasdanika.sdk.runtime.models.jvm.Type;
import org.nasdanika.sdk.runtime.models.jvm.TypeKind;

/**
 * Makes a model of the modules of a JVM: this one, or one that is installed elsewhere and does not
 * run. What modules declare comes from their descriptors, what they read from the configuration, and
 * types and members from the class files, with the JDK's class file API. No class is loaded.
 *
 * <p>
 * A stand-in for the loaders that the runtime plans for its JVM model.
 */
public final class ModuleScanner implements Closeable {

	/** How far down to go. Each level is about ten times as many elements as the one before it. */
	public enum Detail {

		/** Modules, their directives and their packages. */
		MODULES,
		/** And the types in the packages. */
		TYPES,
		/** And the methods and the fields of the types. */
		MEMBERS

	}

	private static final JvmFactory JVM = JvmFactory.eINSTANCE;

	private final Configuration configuration;
	private final boolean live;
	private final Detail detail;
	private final FileSystem image;

	private ModuleScanner(Configuration configuration, boolean live, Detail detail, FileSystem image) {
		this.configuration = configuration;
		this.live = live;
		this.detail = detail;
		this.image = image;
	}

	/** The modules of the JVM that runs this. */
	public static ModuleScanner running(Detail detail) {
		return new ModuleScanner(ModuleLayer.boot().configuration(), true, detail, null);
	}

	/**
	 * The modules that those of this JVM need which are not of the JDK. The JVM has more: it adds the
	 * modules that provide a service that another one uses, and nobody has to require them.
	 */
	public static ModuleScanner withoutServices(Detail detail) {
		Map<String, ModuleReference> modules = byName(
				ModuleLayer.boot().configuration().modules().stream().map(ResolvedModule::reference));
		List<String> roots = modules.keySet().stream()
				.filter(name -> !name.startsWith("java.") && !name.startsWith("jdk."))
				.toList();
		return of(finder(modules), roots, detail);
	}

	/** Some modules, and those that they need. */
	public static ModuleScanner of(ModuleFinder modules, Collection<String> roots, Detail detail) {
		return new ModuleScanner(resolve(modules, roots), false, detail, null);
	}

	/** All modules of another JDK, of version 9 or later. */
	public static ModuleScanner of(Path javaHome, Detail detail) throws IOException {
		FileSystem image = FileSystems.newFileSystem(
				URI.create("jrt:/"), Map.of("java.home", javaHome.toString()));
		Map<String, ModuleReference> modules = byName(
				ModuleFinder.of(image.getPath("/modules")).findAll().stream()
						.map(ModuleScanner::unhashed));
		return new ModuleScanner(resolve(finder(modules), modules.keySet()), false, detail, image);
	}

	private static Configuration resolve(ModuleFinder modules, Collection<String> roots) {
		return Configuration.resolve(
				modules, List.of(Configuration.empty()), ModuleFinder.of(), roots);
	}

	/**
	 * A module of a JDK carries the hashes of others, of the files that they were once packaged in. There
	 * are no such files in an image, and resolution would fail looking for them.
	 */
	private static ModuleReference unhashed(ModuleReference module) {
		return new ModuleReference(module.descriptor(), module.location().orElse(null)) {

			@Override
			public ModuleReader open() throws IOException {
				return module.open();
			}

		};
	}

	private static Map<String, ModuleReference> byName(Stream<ModuleReference> modules) {
		return modules.collect(Collectors.toMap(module -> module.descriptor().name(), Function.identity()));
	}

	private static ModuleFinder finder(Map<String, ModuleReference> modules) {
		return new ModuleFinder() {

			@Override
			public Optional<ModuleReference> find(String name) {
				return Optional.ofNullable(modules.get(name));
			}

			@Override
			public Set<ModuleReference> findAll() {
				return Set.copyOf(modules.values());
			}

		};
	}

	@Override
	public void close() {
		if (image != null) {
			try {
				image.close();
			} catch (IOException e) {
				throw new UncheckedIOException(e);
			}
		}
	}

	/** Whose modules these are, such as JDK 25.0.4. */
	public String getTitle() {
		return "JDK " + configuration.findModule("java.base")
				.flatMap(base -> base.reference().descriptor().rawVersion())
				.orElse("of an unknown version");
	}

	/** A model of the modules, all in memory. */
	public JavaVirtualMachine scan() {
		JavaVirtualMachine vm = JVM.createJavaVirtualMachine();
		vm.setLive(live);
		List<Module> modules = configuration.modules().parallelStream()
				.map(this::module)
				.sorted(Comparator.comparing(Module::getName))
				.toList();
		vm.getModules().addAll(modules);
		describe(vm);

		Layer layer = JVM.createLayer();
		layer.setName("boot");
		layer.setBoot(true);
		layer.getModules().addAll(modules);
		vm.getLayers().add(layer);

		new Linker(modules).link(configuration);
		return vm;
	}

	private void describe(JavaVirtualMachine vm) {
		configuration.findModule("java.base").map(base -> base.reference().descriptor()).ifPresent(base -> {
			base.version().ifPresent(version -> vm.setSpecificationVersion(String.valueOf(Runtime.Version.parse(version.toString()).feature())));
			vm.setVmVersion(base.rawVersion().orElse(null));
		});
		if (live) {
			vm.setVmName(System.getProperty("java.vm.name"));
			vm.setVmVersion(System.getProperty("java.vm.version"));
			vm.setVmVendor(System.getProperty("java.vm.vendor"));
		}
	}

	// --- Modules ---

	private Module module(ResolvedModule resolved) {
		ModuleDescriptor descriptor = resolved.reference().descriptor();
		Module module = JVM.createModule();
		module.setName(descriptor.name());
		module.setId("jvm:module/" + descriptor.name());
		module.setNamed(true);
		descriptor.rawVersion().ifPresent(module::setVersion);
		descriptor.mainClass().ifPresent(module::setMainClassName);
		descriptor.modifiers().stream().sorted().forEach(modifier -> module.getModifiers().add(ModuleModifier.valueOf(modifier.name())));
		module.getUses().addAll(new TreeSet<>(descriptor.uses()));

		Map<String, Package> packages = new TreeMap<>();
		for (String name: new TreeSet<>(descriptor.packages())) {
			Package element = JVM.createPackage();
			element.setName(name);
			element.setId("jvm:package/" + name);
			packages.put(name, element);
		}
		module.getPackages().addAll(packages.values());

		descriptor.requires().stream().sorted().forEach(declared -> {
			Requires requires = JVM.createRequires();
			requires.setName(declared.name());
			declared.modifiers().stream().sorted().forEach(modifier -> requires.getModifiers().add(RequiresModifier.valueOf(modifier.name())));
			declared.rawCompiledVersion().ifPresent(requires::setCompiledVersion);
			module.getRequires().add(requires);
		});
		descriptor.exports().stream().sorted().forEach(declared -> {
			Exports exports = JVM.createExports();
			exports.setName(declared.source());
			declared.modifiers().stream().sorted().forEach(modifier -> exports.getModifiers().add(DirectiveModifier.valueOf(modifier.name())));
			exports.getTargetNames().addAll(new TreeSet<>(declared.targets()));
			exports.setPackage(packages.get(declared.source()));
			module.getExports().add(exports);
		});
		descriptor.opens().stream().sorted().forEach(declared -> {
			Opens opens = JVM.createOpens();
			opens.setName(declared.source());
			declared.modifiers().stream().sorted().forEach(modifier -> opens.getModifiers().add(DirectiveModifier.valueOf(modifier.name())));
			opens.getTargetNames().addAll(new TreeSet<>(declared.targets()));
			opens.setPackage(packages.get(declared.source()));
			module.getOpens().add(opens);
		});
		descriptor.provides().stream().sorted().forEach(declared -> {
			Provides provides = JVM.createProvides();
			provides.setName(declared.service());
			provides.setServiceName(declared.service());
			provides.getProviderNames().addAll(declared.providers());
			module.getProvides().add(provides);
		});

		if (detail != Detail.MODULES) {
			types(resolved, module, packages);
		}
		return module;
	}

	private void types(ResolvedModule resolved, Module module, Map<String, Package> packages) {
		try (ModuleReader reader = resolved.reference().open(); Stream<String> resources = reader.list()) {
			for (String resource: resources.filter(ModuleScanner::isType).sorted().toList()) {
				byte[] bytes = reader.open(resource).orElseThrow().readAllBytes();
				Package owner = packages.get(packageName(resource));
				if (owner != null) {
					Type type = type(ClassFile.of().parse(bytes));
					type.setModule(module);
					owner.getTypes().add(type);
				}
			}
		} catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	private static boolean isType(String resource) {
		return resource.endsWith(".class")
				&& !resource.startsWith("META-INF/")
				&& !resource.endsWith("module-info.class")
				&& !resource.endsWith("package-info.class");
	}

	private static String packageName(String resource) {
		int slash = resource.lastIndexOf('/');
		return slash < 0 ? "" : resource.substring(0, slash).replace('/', '.');
	}

	// --- Types ---

	private static String binaryName(ClassEntry entry) {
		return entry.asInternalName().replace('/', '.');
	}

	/** The binary name of a type that a descriptor names, or null for a primitive one. An array is named by its elements. */
	private static String binaryName(ClassDesc type) {
		ClassDesc element = type;
		while (element.isArray()) {
			element = element.componentType();
		}
		String descriptor = element.descriptorString();
		return element.isPrimitive() ? null : descriptor.substring(1, descriptor.length() - 1).replace('/', '.');
	}

	private Type type(ClassModel source) {
		String binaryName = binaryName(source.thisClass());
		int flags = source.flags().flagsMask();
		for (InnerClassInfo inner: source.findAttribute(Attributes.innerClasses()).map(attribute -> attribute.classes()).orElse(List.of())) {
			if (inner.innerClass().equals(source.thisClass())) { // The flags of the class itself know neither protected nor private
				flags = inner.flagsMask();
			}
		}
		Type type = JVM.createType();
		type.setName(binaryName.substring(binaryName.lastIndexOf('.') + 1));
		type.setBinaryName(binaryName);
		type.setId("jvm:type/" + binaryName);
		type.setDescriptor(source.thisClass().asSymbol().descriptorString());
		type.setKind(is(flags, ClassFile.ACC_ANNOTATION) ? TypeKind.ANNOTATION
				: is(flags, ClassFile.ACC_INTERFACE) ? TypeKind.INTERFACE
				: is(flags, ClassFile.ACC_ENUM) ? TypeKind.ENUM
				: source.findAttribute(Attributes.record()).isPresent() ? TypeKind.RECORD
				: TypeKind.CLASS);
		type.setAccess(access(flags));
		type.setAbstract(is(flags, ClassFile.ACC_ABSTRACT));
		type.setFinal(is(flags, ClassFile.ACC_FINAL));
		type.setSynthetic(is(flags, ClassFile.ACC_SYNTHETIC));
		type.setSealed(source.findAttribute(Attributes.permittedSubclasses()).isPresent());
		type.setClassFileVersion(source.majorVersion());
		type.setSignature(source.findAttribute(Attributes.signature()).map(ModuleScanner::signature).orElse(null));
		if (detail == Detail.MEMBERS) {
			source.methods().forEach(method -> type.getMethods().add(method(binaryName, method)));
			source.fields().forEach(field -> type.getFields().add(field(binaryName, field)));
		}
		superTypes.put(type, new SuperTypes(
				source.superclass().map(ModuleScanner::binaryName).orElse(null),
				source.interfaces().stream().map(ModuleScanner::binaryName).toList()));
		return type;
	}

	private static String signature(SignatureAttribute attribute) {
		return attribute.signature().stringValue();
	}

	/** Old compilers have set bits that mean nothing, so the bits are tested one by one. */
	private static boolean is(int flags, int flag) {
		return (flags & flag) != 0;
	}

	private static AccessLevel access(int flags) {
		return is(flags, ClassFile.ACC_PUBLIC) ? AccessLevel.PUBLIC
				: is(flags, ClassFile.ACC_PROTECTED) ? AccessLevel.PROTECTED
				: is(flags, ClassFile.ACC_PRIVATE) ? AccessLevel.PRIVATE
				: AccessLevel.PACKAGE;
	}

	// --- Members ---

	private static void member(Member member, String name, String descriptor, int flags, Optional<SignatureAttribute> signature) {
		member.setName(name);
		member.setDescriptor(descriptor);
		member.setAccess(access(flags));
		member.setStatic(is(flags, ClassFile.ACC_STATIC));
		member.setFinal(is(flags, ClassFile.ACC_FINAL));
		member.setSynthetic(is(flags, ClassFile.ACC_SYNTHETIC));
		member.setSignature(signature.map(ModuleScanner::signature).orElse(null));
	}

	private static Method method(String owner, MethodModel source) {
		Method method = JVM.createMethod();
		String name = source.methodName().stringValue();
		String descriptor = source.methodType().stringValue();
		int flags = source.flags().flagsMask();
		member(method, name, descriptor, flags, source.findAttribute(Attributes.signature()));
		method.setId("jvm:method/" + owner + "#" + name + descriptor);
		method.setAbstract(is(flags, ClassFile.ACC_ABSTRACT));
		method.setSynchronized(is(flags, ClassFile.ACC_SYNCHRONIZED));
		method.setNative(is(flags, ClassFile.ACC_NATIVE));
		method.setBridge(is(flags, ClassFile.ACC_BRIDGE));
		method.setVarargs(is(flags, ClassFile.ACC_VARARGS));

		MethodTypeDesc type = source.methodTypeSymbol();
		method.setReturnDescriptor(type.returnType().descriptorString());
		source.findAttribute(Attributes.exceptions()).ifPresent(exceptions ->
				exceptions.exceptions().forEach(thrown -> method.getThrownTypeNames().add(binaryName(thrown))));

		List<MethodParameterInfo> names = source.findAttribute(Attributes.methodParameters()).map(attribute -> attribute.parameters()).orElse(List.of());
		for (int i = 0; i < names.size() && names.size() == type.parameterCount(); ++i) { // The descriptor has the others
			Parameter parameter = JVM.createParameter();
			parameter.setId("jvm:parameter/" + owner + "#" + name + descriptor + "#" + i);
			parameter.setIndex(i);
			parameter.setDescriptor(type.parameterType(i).descriptorString());
			names.get(i).name().ifPresent(parameterName -> parameter.setName(parameterName.stringValue()));
			method.getParameters().add(parameter);
		}
		return method;
	}

	private static Field field(String owner, FieldModel source) {
		Field field = JVM.createField();
		String name = source.fieldName().stringValue();
		String descriptor = source.fieldType().stringValue();
		int flags = source.flags().flagsMask();
		member(field, name, descriptor, flags, source.findAttribute(Attributes.signature()));
		field.setId("jvm:field/" + owner + "#" + name + ":" + descriptor);
		field.setTransient(is(flags, ClassFile.ACC_TRANSIENT));
		field.setVolatile(is(flags, ClassFile.ACC_VOLATILE));
		field.setEnumConstant(is(flags, ClassFile.ACC_ENUM));
		field.setConstantValue(source.findAttribute(Attributes.constantValue()).map(ModuleScanner::constantValue).orElse(null));
		return field;
	}

	private static String constantValue(ConstantValueAttribute attribute) {
		Object value = attribute.constant().constantValue();
		return value instanceof String string ? escape(string) : String.valueOf(value);
	}

	/** As the source of Java would have it between the quotes, so that no database and no XML minds it. */
	private static String escape(String value) {
		StringBuilder ret = new StringBuilder();
		for (int i = 0; i < value.length(); ++i) {
			char c = value.charAt(i);
			switch (c) {
				case '\\' -> ret.append("\\\\");
				case '"' -> ret.append("\\\"");
				case '\n' -> ret.append("\\n");
				case '\r' -> ret.append("\\r");
				case '\t' -> ret.append("\\t");
				default -> {
					if (Character.isHighSurrogate(c) && i + 1 < value.length() && Character.isLowSurrogate(value.charAt(i + 1))) {
						ret.append(c).append(value.charAt(++i));
					} else if (c < ' ' || Character.isSurrogate(c) || c == 0xFFFE || c == 0xFFFF) {
						ret.append(String.format("\\u%04x", (int) c));
					} else {
						ret.append(c);
					}
				}
			}
		}
		return ret.toString();
	}

	// --- References ---

	private record SuperTypes(String superType, List<String> interfaces) {}

	/** By type, until all types are there and can be referred to. */
	private final Map<Type, SuperTypes> superTypes = new ConcurrentHashMap<>();

	/** Turns the names of what the model has into references to it. */
	private final class Linker {

		private final Map<String, Module> modules = new HashMap<>();
		private final Map<String, Type> types = new HashMap<>();

		Linker(List<Module> modules) {
			for (Module module: modules) {
				this.modules.put(module.getName(), module);
				module.getPackages().forEach(element -> element.getTypes().forEach(type -> types.put(type.getBinaryName(), type)));
			}
		}

		private List<Type> types(Collection<String> names) {
			return names.stream().map(types::get).filter(Objects::nonNull).toList();
		}

		private List<Module> modules(Collection<String> names) {
			return names.stream().map(modules::get).filter(Objects::nonNull).toList();
		}

		void link(Configuration configuration) {
			for (ResolvedModule resolved: configuration.modules()) {
				modules.get(resolved.name()).getReads().addAll(modules(new TreeSet<>(resolved.reads().stream().map(ResolvedModule::name).toList())));
			}
			for (Module module: modules.values()) {
				module.getRequires().forEach(requires -> requires.setModule(modules.get(requires.getName())));
				module.getExports().forEach(exports -> exports.getTargets().addAll(modules(exports.getTargetNames())));
				module.getOpens().forEach(opens -> opens.getTargets().addAll(modules(opens.getTargetNames())));
				module.getProvides().forEach(provides -> {
					provides.setService(types.get(provides.getServiceName()));
					provides.getProviders().addAll(types(provides.getProviderNames()));
				});
				module.getPackages().forEach(element -> element.getTypes().forEach(this::link));
			}
		}

		private void link(Type type) {
			SuperTypes names = superTypes.get(type);
			type.setSuperType(names.superType() == null ? null : types.get(names.superType()));
			type.getInterfaces().addAll(types(names.interfaces()));
			type.getMethods().forEach(method -> {
				method.setReturnType(types.get(binaryName(ClassDesc.ofDescriptor(method.getReturnDescriptor()))));
				method.getThrownTypes().addAll(types(method.getThrownTypeNames()));
				method.getParameters().forEach(parameter -> parameter.setType(types.get(binaryName(ClassDesc.ofDescriptor(parameter.getDescriptor())))));
			});
			type.getFields().forEach(field -> field.setType(types.get(binaryName(ClassDesc.ofDescriptor(field.getDescriptor())))));
		}

	}

}
