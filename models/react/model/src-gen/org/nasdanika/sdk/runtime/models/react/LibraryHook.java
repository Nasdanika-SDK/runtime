/**
 */
package org.nasdanika.sdk.runtime.models.react;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Library Hook</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A hook of a component library, e.g. useNodesState of React Flow, rendered reflectively:
 * const [bindings] = hook(arguments).
 * 
 * On classes, looked up on the class and then its supertypes:
 * - hook: hook function name.
 * - module: module specifier to import the hook from.
 * 
 * Arguments are the features of the subclass which are set, or required, in feature order,
 * rendered like library component props.
 * <!-- end-model-doc -->
 *
 *
 * @see org.nasdanika.sdk.runtime.models.react.ReactPackage#getLibraryHook()
 * @model abstract="true"
 * @generated
 */
public interface LibraryHook extends Hook {
} // LibraryHook
