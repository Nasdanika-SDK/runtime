package org.nasdanika.sdk.runtime.tests.jvm;

import java.lang.constant.ClassDesc;
import java.lang.constant.MethodTypeDesc;
import java.util.stream.Collectors;

import org.eclipse.emf.ecore.EObject;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.jvm.Field;
import org.nasdanika.sdk.runtime.models.jvm.JvmElement;
import org.nasdanika.sdk.runtime.models.jvm.Member;
import org.nasdanika.sdk.runtime.models.jvm.Method;
import org.nasdanika.sdk.runtime.models.jvm.Type;

/** What elements of the JVM model are called where people read them. */
public final class Labels {

	private Labels() {
	}

	/** Among its siblings: overloaded methods are told apart by their types. */
	public static String of(JvmElement element) {
		return element instanceof Method method ? method.getName() + MethodTypeDesc.ofDescriptor(method.getDescriptor()).displayDescriptor() : element.getName();
	}

	/** Anywhere: a type with its package, a member with its type. */
	public static String full(EObject element) {
		return switch (element) {
			case null -> "nothing";
			case Type type -> type.getBinaryName();
			case Member member when member.eContainer() instanceof Type type -> type.getBinaryName() + "." + of(member);
			case JvmElement other -> of(other);
			case Named named -> named.getName();
			default -> element.eClass().getName();
		};
	}

	/** As it would be declared, with simple names of types. Generics are left out. */
	public static String declaration(Member member) {
		StringBuilder ret = new StringBuilder();
		switch (member.getAccess()) {
			case PUBLIC -> ret.append("public ");
			case PROTECTED -> ret.append("protected ");
			case PRIVATE -> ret.append("private ");
			case PACKAGE -> { }
		}
		append(ret, member.isStatic(), "static");
		append(ret, member.isFinal(), "final");
		switch (member) {
			case Method method -> {
				append(ret, method.isAbstract(), "abstract");
				append(ret, method.isSynchronized(), "synchronized");
				append(ret, method.isNative(), "native");
				MethodTypeDesc type = MethodTypeDesc.ofDescriptor(method.getDescriptor());
				ret.append(type.returnType().displayName()).append(' ').append(method.getName())
						.append(type.parameterList().stream().map(ClassDesc::displayName).collect(Collectors.joining(", ", "(", ")")));
			}
			case Field field -> {
				append(ret, field.isTransient(), "transient");
				append(ret, field.isVolatile(), "volatile");
				ret.append(ClassDesc.ofDescriptor(field.getDescriptor()).displayName()).append(' ').append(field.getName());
				if (field.getConstantValue() != null) {
					ret.append(" = ").append(field.getConstantValue());
				}
			}
			default -> ret.append(member.getName());
		}
		return ret.toString();
	}

	private static void append(StringBuilder text, boolean flag, String word) {
		if (flag) {
			text.append(word).append(' ');
		}
	}

}
