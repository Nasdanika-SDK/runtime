/**
 */
package org.nasdanika.sdk.runtime.models.core.impl;

import java.lang.reflect.InvocationTargetException;

import java.math.BigDecimal;

import java.time.LocalDate;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.AbstractModelElement;
import org.nasdanika.sdk.runtime.models.core.CorePackage;
import org.nasdanika.sdk.runtime.models.core.ModelElement;

import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog;

import org.nasdanika.sdk.runtime.models.core.base.BasePackage;
import org.nasdanika.sdk.runtime.models.core.base.Named;
import org.nasdanika.sdk.runtime.models.core.base.NamedElement;

import org.nasdanika.sdk.runtime.models.core.decision.analysis.Analysis;
import org.nasdanika.sdk.runtime.models.core.decision.analysis.Comparand;

import org.nasdanika.sdk.runtime.models.core.decision.binding.Binding;
import org.nasdanika.sdk.runtime.models.core.decision.binding.BindingPackage;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariableElement;
import org.nasdanika.sdk.runtime.models.core.decision.binding.VariationPoint;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.kind.AbstractKind;
import org.nasdanika.sdk.runtime.models.core.kind.KindPackage;
import org.nasdanika.sdk.runtime.models.core.kind.Kinded;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage.Literals;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.AbstractDimension;
import org.nasdanika.sdk.runtime.models.core.occupancy.DimensionCatalog;
import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.related.Related;
import org.nasdanika.sdk.runtime.models.core.related.RelatedPackage;
import org.nasdanika.sdk.runtime.models.core.related.Relationship;

import org.nasdanika.sdk.runtime.models.core.requirement.AbstractRequirement;
import org.nasdanika.sdk.runtime.models.core.requirement.Requirement;
import org.nasdanika.sdk.runtime.models.core.requirement.RequirementPackage;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfaction;
import org.nasdanika.sdk.runtime.models.core.requirement.Satisfier;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;
import org.nasdanika.sdk.runtime.models.core.role.Role;
import org.nasdanika.sdk.runtime.models.core.role.RolePackage;
import org.nasdanika.sdk.runtime.models.core.role.Undergoer;

import org.nasdanika.sdk.runtime.models.core.seal.EncryptedFeature;
import org.nasdanika.sdk.runtime.models.core.seal.SealPackage;
import org.nasdanika.sdk.runtime.models.core.seal.SealedElement;
import org.nasdanika.sdk.runtime.models.core.seal.Signature;
import org.nasdanika.sdk.runtime.models.core.seal.VariantFeature;

import org.nasdanika.sdk.runtime.models.core.work.AbstractWork;
import org.nasdanika.sdk.runtime.models.core.work.Work;
import org.nasdanika.sdk.runtime.models.core.work.WorkPackage;
import org.nasdanika.sdk.runtime.models.core.work.Workable;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Model Element</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getParent <em>Parent</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getDimensions <em>Dimensions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getCommodities <em>Commodities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getAccounts <em>Accounts</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getSources <em>Sources</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getCurrency <em>Currency</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getEntryLifecycles <em>Entry Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getActors <em>Actors</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getRequirements <em>Requirements</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getVariationPoints <em>Variation Points</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getAnalyses <em>Analyses</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getBindings <em>Bindings</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.impl.ModelElementImpl#getElements <em>Elements</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ModelElementImpl extends org.nasdanika.sdk.runtime.models.core.base.impl.ModelElementImpl implements ModelElement {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ModelElementImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CorePackage.Literals.MODEL_ELEMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String getName() {
		return (String)eDynamicGet(CorePackage.MODEL_ELEMENT__NAME, BasePackage.Literals.NAMED__NAME, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setName(String newName) {
		eDynamicSet(CorePackage.MODEL_ELEMENT__NAME, BasePackage.Literals.NAMED__NAME, newName);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(CorePackage.MODEL_ELEMENT__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ModelElement getParent() {
		return (ModelElement)eDynamicGet(CorePackage.MODEL_ELEMENT__PARENT, CorePackage.Literals.ABSTRACT_MODEL_ELEMENT__PARENT, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ModelElement basicGetParent() {
		return (ModelElement)eDynamicGet(CorePackage.MODEL_ELEMENT__PARENT, CorePackage.Literals.ABSTRACT_MODEL_ELEMENT__PARENT, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetParent(ModelElement newParent, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newParent, CorePackage.MODEL_ELEMENT__PARENT, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setParent(ModelElement newParent) {
		eDynamicSet(CorePackage.MODEL_ELEMENT__PARENT, CorePackage.Literals.ABSTRACT_MODEL_ELEMENT__PARENT, newParent);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractDimension> getDimensions() {
		return (EList<AbstractDimension>)eDynamicGet(CorePackage.MODEL_ELEMENT__DIMENSIONS, OccupancyPackage.Literals.DIMENSION_CATALOG__DIMENSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCommodity> getCommodities() {
		return (EList<AbstractCommodity>)eDynamicGet(CorePackage.MODEL_ELEMENT__COMMODITIES, AccountingPackage.Literals.COMMODITY_CATALOG__COMMODITIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractAccount> getAccounts() {
		return (EList<AbstractAccount>)eDynamicGet(CorePackage.MODEL_ELEMENT__ACCOUNTS, AccountingPackage.Literals.ACCOUNT_CATALOG__ACCOUNTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractSource> getSources() {
		return (EList<AbstractSource>)eDynamicGet(CorePackage.MODEL_ELEMENT__SOURCES, AccountingPackage.Literals.SOURCE_CATALOG__SOURCES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(CorePackage.MODEL_ELEMENT__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(CorePackage.MODEL_ELEMENT__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getCurrency() {
		return (Commodity)eDynamicGet(CorePackage.MODEL_ELEMENT__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity basicGetCurrency() {
		return (Commodity)eDynamicGet(CorePackage.MODEL_ELEMENT__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCurrency(Commodity newCurrency) {
		eDynamicSet(CorePackage.MODEL_ELEMENT__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, newCurrency);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getEntryLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(CorePackage.MODEL_ELEMENT__ENTRY_LIFECYCLES, AccountingPackage.Literals.LEDGER__ENTRY_LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActor> getActors() {
		return (EList<AbstractActor>)eDynamicGet(CorePackage.MODEL_ELEMENT__ACTORS, AccountingPackage.Literals.LEDGER__ACTORS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractRequirement> getRequirements() {
		return (EList<AbstractRequirement>)eDynamicGet(CorePackage.MODEL_ELEMENT__REQUIREMENTS, RequirementPackage.Literals.SATISFIER__REQUIREMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariationPoint> getVariationPoints() {
		return (EList<VariationPoint>)eDynamicGet(CorePackage.MODEL_ELEMENT__VARIATION_POINTS, BindingPackage.Literals.VARIABLE_ELEMENT__VARIATION_POINTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Analysis> getAnalyses() {
		return (EList<Analysis>)eDynamicGet(CorePackage.MODEL_ELEMENT__ANALYSES, BindingPackage.Literals.VARIABLE_ELEMENT__ANALYSES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Binding> getBindings() {
		return (EList<Binding>)eDynamicGet(CorePackage.MODEL_ELEMENT__BINDINGS, BindingPackage.Literals.VARIABLE_ELEMENT__BINDINGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(CorePackage.MODEL_ELEMENT__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(CorePackage.MODEL_ELEMENT__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(CorePackage.MODEL_ELEMENT__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(CorePackage.MODEL_ELEMENT__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(CorePackage.MODEL_ELEMENT__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(CorePackage.MODEL_ELEMENT__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(CorePackage.MODEL_ELEMENT__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(CorePackage.MODEL_ELEMENT__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Stage> getCurrent() {
		UnmodifiableEList<Stage> _xblockexpression = null;
		{
			final LinkedHashSet<Stage> stages = new LinkedHashSet<Stage>();
			EList<Sojourn> _sojourns = this.getSojourns();
			for (final Sojourn sojourn : _sojourns) {
				if (((sojourn.getEnd() == null) && (sojourn.getStage() != null))) {
					stages.add(sojourn.getStage());
				}
			}
			int _size = stages.size();
			Object[] _array = stages.toArray();
			_xblockexpression = new UnmodifiableEList<Stage>(((InternalEObject) this), Literals.STAGED__CURRENT, _size, _array);
		}
		return _xblockexpression;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractModelElement> getElements() {
		return (EList<AbstractModelElement>)eDynamicGet(CorePackage.MODEL_ELEMENT__ELEMENTS, CorePackage.Literals.MODEL_ELEMENT__ELEMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Binding> getCurrentBindings() {
		return org.nasdanika.sdk.runtime.models.core.util.DecisionSupport.getCurrentBindings(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<VariationPoint> getOpenVariationPoints() {
		return org.nasdanika.sdk.runtime.models.core.util.DecisionSupport.getOpenVariationPoints(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Satisfaction> getSatisfactions() {
		return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getSatisfactions(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Requirement> getAllRequirements() {
		return org.nasdanika.sdk.runtime.models.core.util.RequirementSupport.getAllRequirements(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public BigDecimal balance(final String accountId, final Commodity commodity, final LocalDate date) {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.balance(this, accountId, commodity, date);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<Work> getAllWork() {
		return org.nasdanika.sdk.runtime.models.core.util.WorkSupport.getAllWork(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case CorePackage.MODEL_ELEMENT__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__PARENT:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetParent((ModelElement)otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__COMMODITIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCommodities()).basicAdd(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ACCOUNTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAccounts()).basicAdd(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__SOURCES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getSources()).basicAdd(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__REQUIREMENTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRequirements()).basicAdd(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__VARIATION_POINTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getVariationPoints()).basicAdd(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ELEMENTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getElements()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case CorePackage.MODEL_ELEMENT__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__PARENT:
				return basicSetParent(null, msgs);
			case CorePackage.MODEL_ELEMENT__DIMENSIONS:
				return ((InternalEList<?>)getDimensions()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__COMMODITIES:
				return ((InternalEList<?>)getCommodities()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ACCOUNTS:
				return ((InternalEList<?>)getAccounts()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__SOURCES:
				return ((InternalEList<?>)getSources()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ENTRY_LIFECYCLES:
				return ((InternalEList<?>)getEntryLifecycles()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ACTORS:
				return ((InternalEList<?>)getActors()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__REQUIREMENTS:
				return ((InternalEList<?>)getRequirements()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__VARIATION_POINTS:
				return ((InternalEList<?>)getVariationPoints()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ANALYSES:
				return ((InternalEList<?>)getAnalyses()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__BINDINGS:
				return ((InternalEList<?>)getBindings()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case CorePackage.MODEL_ELEMENT__ELEMENTS:
				return ((InternalEList<?>)getElements()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case CorePackage.MODEL_ELEMENT__PARENT:
				return eInternalContainer().eInverseRemove(this, CorePackage.MODEL_ELEMENT__ELEMENTS, ModelElement.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case CorePackage.MODEL_ELEMENT__NAME:
				return getName();
			case CorePackage.MODEL_ELEMENT__RELATIONSHIPS:
				return getRelationships();
			case CorePackage.MODEL_ELEMENT__PARENT:
				if (resolve) return getParent();
				return basicGetParent();
			case CorePackage.MODEL_ELEMENT__DIMENSIONS:
				return getDimensions();
			case CorePackage.MODEL_ELEMENT__COMMODITIES:
				return getCommodities();
			case CorePackage.MODEL_ELEMENT__ACCOUNTS:
				return getAccounts();
			case CorePackage.MODEL_ELEMENT__SOURCES:
				return getSources();
			case CorePackage.MODEL_ELEMENT__ROLES:
				return getRoles();
			case CorePackage.MODEL_ELEMENT__WORK:
				return getWork();
			case CorePackage.MODEL_ELEMENT__CURRENCY:
				if (resolve) return getCurrency();
				return basicGetCurrency();
			case CorePackage.MODEL_ELEMENT__ENTRY_LIFECYCLES:
				return getEntryLifecycles();
			case CorePackage.MODEL_ELEMENT__ACTORS:
				return getActors();
			case CorePackage.MODEL_ELEMENT__REQUIREMENTS:
				return getRequirements();
			case CorePackage.MODEL_ELEMENT__VARIATION_POINTS:
				return getVariationPoints();
			case CorePackage.MODEL_ELEMENT__ANALYSES:
				return getAnalyses();
			case CorePackage.MODEL_ELEMENT__BINDINGS:
				return getBindings();
			case CorePackage.MODEL_ELEMENT__KINDS:
				return getKinds();
			case CorePackage.MODEL_ELEMENT__OCCUPANCIES:
				return getOccupancies();
			case CorePackage.MODEL_ELEMENT__ACCESS_CONTROL:
				return getAccessControl();
			case CorePackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case CorePackage.MODEL_ELEMENT__VARIANT_FEATURES:
				return getVariantFeatures();
			case CorePackage.MODEL_ELEMENT__SIGNATURES:
				return getSignatures();
			case CorePackage.MODEL_ELEMENT__LIFECYCLES:
				return getLifecycles();
			case CorePackage.MODEL_ELEMENT__SOJOURNS:
				return getSojourns();
			case CorePackage.MODEL_ELEMENT__CURRENT:
				return getCurrent();
			case CorePackage.MODEL_ELEMENT__ELEMENTS:
				return getElements();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case CorePackage.MODEL_ELEMENT__NAME:
				setName((String)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__PARENT:
				setParent((ModelElement)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__DIMENSIONS:
				getDimensions().clear();
				getDimensions().addAll((Collection<? extends AbstractDimension>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__COMMODITIES:
				getCommodities().clear();
				getCommodities().addAll((Collection<? extends AbstractCommodity>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ACCOUNTS:
				getAccounts().clear();
				getAccounts().addAll((Collection<? extends AbstractAccount>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__SOURCES:
				getSources().clear();
				getSources().addAll((Collection<? extends AbstractSource>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__CURRENCY:
				setCurrency((Commodity)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				getEntryLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ACTORS:
				getActors().clear();
				getActors().addAll((Collection<? extends AbstractActor>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__REQUIREMENTS:
				getRequirements().clear();
				getRequirements().addAll((Collection<? extends AbstractRequirement>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__VARIATION_POINTS:
				getVariationPoints().clear();
				getVariationPoints().addAll((Collection<? extends VariationPoint>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ANALYSES:
				getAnalyses().clear();
				getAnalyses().addAll((Collection<? extends Analysis>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__BINDINGS:
				getBindings().clear();
				getBindings().addAll((Collection<? extends Binding>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case CorePackage.MODEL_ELEMENT__ELEMENTS:
				getElements().clear();
				getElements().addAll((Collection<? extends AbstractModelElement>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case CorePackage.MODEL_ELEMENT__NAME:
				setName(NAME_EDEFAULT);
				return;
			case CorePackage.MODEL_ELEMENT__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case CorePackage.MODEL_ELEMENT__PARENT:
				setParent((ModelElement)null);
				return;
			case CorePackage.MODEL_ELEMENT__DIMENSIONS:
				getDimensions().clear();
				return;
			case CorePackage.MODEL_ELEMENT__COMMODITIES:
				getCommodities().clear();
				return;
			case CorePackage.MODEL_ELEMENT__ACCOUNTS:
				getAccounts().clear();
				return;
			case CorePackage.MODEL_ELEMENT__SOURCES:
				getSources().clear();
				return;
			case CorePackage.MODEL_ELEMENT__ROLES:
				getRoles().clear();
				return;
			case CorePackage.MODEL_ELEMENT__WORK:
				getWork().clear();
				return;
			case CorePackage.MODEL_ELEMENT__CURRENCY:
				setCurrency((Commodity)null);
				return;
			case CorePackage.MODEL_ELEMENT__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				return;
			case CorePackage.MODEL_ELEMENT__ACTORS:
				getActors().clear();
				return;
			case CorePackage.MODEL_ELEMENT__REQUIREMENTS:
				getRequirements().clear();
				return;
			case CorePackage.MODEL_ELEMENT__VARIATION_POINTS:
				getVariationPoints().clear();
				return;
			case CorePackage.MODEL_ELEMENT__ANALYSES:
				getAnalyses().clear();
				return;
			case CorePackage.MODEL_ELEMENT__BINDINGS:
				getBindings().clear();
				return;
			case CorePackage.MODEL_ELEMENT__KINDS:
				getKinds().clear();
				return;
			case CorePackage.MODEL_ELEMENT__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case CorePackage.MODEL_ELEMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case CorePackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case CorePackage.MODEL_ELEMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case CorePackage.MODEL_ELEMENT__SIGNATURES:
				getSignatures().clear();
				return;
			case CorePackage.MODEL_ELEMENT__LIFECYCLES:
				getLifecycles().clear();
				return;
			case CorePackage.MODEL_ELEMENT__SOJOURNS:
				getSojourns().clear();
				return;
			case CorePackage.MODEL_ELEMENT__ELEMENTS:
				getElements().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case CorePackage.MODEL_ELEMENT__NAME:
				return NAME_EDEFAULT == null ? getName() != null : !NAME_EDEFAULT.equals(getName());
			case CorePackage.MODEL_ELEMENT__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case CorePackage.MODEL_ELEMENT__PARENT:
				return basicGetParent() != null;
			case CorePackage.MODEL_ELEMENT__DIMENSIONS:
				return !getDimensions().isEmpty();
			case CorePackage.MODEL_ELEMENT__COMMODITIES:
				return !getCommodities().isEmpty();
			case CorePackage.MODEL_ELEMENT__ACCOUNTS:
				return !getAccounts().isEmpty();
			case CorePackage.MODEL_ELEMENT__SOURCES:
				return !getSources().isEmpty();
			case CorePackage.MODEL_ELEMENT__ROLES:
				return !getRoles().isEmpty();
			case CorePackage.MODEL_ELEMENT__WORK:
				return !getWork().isEmpty();
			case CorePackage.MODEL_ELEMENT__CURRENCY:
				return basicGetCurrency() != null;
			case CorePackage.MODEL_ELEMENT__ENTRY_LIFECYCLES:
				return !getEntryLifecycles().isEmpty();
			case CorePackage.MODEL_ELEMENT__ACTORS:
				return !getActors().isEmpty();
			case CorePackage.MODEL_ELEMENT__REQUIREMENTS:
				return !getRequirements().isEmpty();
			case CorePackage.MODEL_ELEMENT__VARIATION_POINTS:
				return !getVariationPoints().isEmpty();
			case CorePackage.MODEL_ELEMENT__ANALYSES:
				return !getAnalyses().isEmpty();
			case CorePackage.MODEL_ELEMENT__BINDINGS:
				return !getBindings().isEmpty();
			case CorePackage.MODEL_ELEMENT__KINDS:
				return !getKinds().isEmpty();
			case CorePackage.MODEL_ELEMENT__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case CorePackage.MODEL_ELEMENT__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case CorePackage.MODEL_ELEMENT__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case CorePackage.MODEL_ELEMENT__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case CorePackage.MODEL_ELEMENT__SIGNATURES:
				return !getSignatures().isEmpty();
			case CorePackage.MODEL_ELEMENT__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case CorePackage.MODEL_ELEMENT__SOJOURNS:
				return !getSojourns().isEmpty();
			case CorePackage.MODEL_ELEMENT__CURRENT:
				return !getCurrent().isEmpty();
			case CorePackage.MODEL_ELEMENT__ELEMENTS:
				return !getElements().isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eBaseStructuralFeatureID(int derivedFeatureID, Class<?> baseClass) {
		if (baseClass == Named.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__NAME: return BasePackage.NAMED__NAME;
				default: return -1;
			}
		}
		if (baseClass == NamedElement.class) {
			switch (derivedFeatureID) {
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == AbstractModelElement.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__PARENT: return CorePackage.ABSTRACT_MODEL_ELEMENT__PARENT;
				default: return -1;
			}
		}
		if (baseClass == DimensionCatalog.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__DIMENSIONS: return OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__COMMODITIES: return AccountingPackage.COMMODITY_CATALOG__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__ACCOUNTS: return AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__SOURCES: return AccountingPackage.SOURCE_CATALOG__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__WORK: return WorkPackage.WORKABLE__WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__CURRENCY: return AccountingPackage.LEDGER__CURRENCY;
				case CorePackage.MODEL_ELEMENT__ENTRY_LIFECYCLES: return AccountingPackage.LEDGER__ENTRY_LIFECYCLES;
				case CorePackage.MODEL_ELEMENT__ACTORS: return AccountingPackage.LEDGER__ACTORS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__REQUIREMENTS: return RequirementPackage.SATISFIER__REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Comparand.class) {
			switch (derivedFeatureID) {
				default: return -1;
			}
		}
		if (baseClass == VariableElement.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__VARIATION_POINTS: return BindingPackage.VARIABLE_ELEMENT__VARIATION_POINTS;
				case CorePackage.MODEL_ELEMENT__ANALYSES: return BindingPackage.VARIABLE_ELEMENT__ANALYSES;
				case CorePackage.MODEL_ELEMENT__BINDINGS: return BindingPackage.VARIABLE_ELEMENT__BINDINGS;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case CorePackage.MODEL_ELEMENT__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case CorePackage.MODEL_ELEMENT__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case CorePackage.MODEL_ELEMENT__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case CorePackage.MODEL_ELEMENT__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case CorePackage.MODEL_ELEMENT__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		return super.eBaseStructuralFeatureID(derivedFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedStructuralFeatureID(int baseFeatureID, Class<?> baseClass) {
		if (baseClass == Named.class) {
			switch (baseFeatureID) {
				case BasePackage.NAMED__NAME: return CorePackage.MODEL_ELEMENT__NAME;
				default: return -1;
			}
		}
		if (baseClass == NamedElement.class) {
			switch (baseFeatureID) {
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return CorePackage.MODEL_ELEMENT__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == AbstractModelElement.class) {
			switch (baseFeatureID) {
				case CorePackage.ABSTRACT_MODEL_ELEMENT__PARENT: return CorePackage.MODEL_ELEMENT__PARENT;
				default: return -1;
			}
		}
		if (baseClass == DimensionCatalog.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS: return CorePackage.MODEL_ELEMENT__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.COMMODITY_CATALOG__COMMODITIES: return CorePackage.MODEL_ELEMENT__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS: return CorePackage.MODEL_ELEMENT__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.SOURCE_CATALOG__SOURCES: return CorePackage.MODEL_ELEMENT__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return CorePackage.MODEL_ELEMENT__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return CorePackage.MODEL_ELEMENT__WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (baseFeatureID) {
				case AccountingPackage.LEDGER__CURRENCY: return CorePackage.MODEL_ELEMENT__CURRENCY;
				case AccountingPackage.LEDGER__ENTRY_LIFECYCLES: return CorePackage.MODEL_ELEMENT__ENTRY_LIFECYCLES;
				case AccountingPackage.LEDGER__ACTORS: return CorePackage.MODEL_ELEMENT__ACTORS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseFeatureID) {
				case RequirementPackage.SATISFIER__REQUIREMENTS: return CorePackage.MODEL_ELEMENT__REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Comparand.class) {
			switch (baseFeatureID) {
				default: return -1;
			}
		}
		if (baseClass == VariableElement.class) {
			switch (baseFeatureID) {
				case BindingPackage.VARIABLE_ELEMENT__VARIATION_POINTS: return CorePackage.MODEL_ELEMENT__VARIATION_POINTS;
				case BindingPackage.VARIABLE_ELEMENT__ANALYSES: return CorePackage.MODEL_ELEMENT__ANALYSES;
				case BindingPackage.VARIABLE_ELEMENT__BINDINGS: return CorePackage.MODEL_ELEMENT__BINDINGS;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return CorePackage.MODEL_ELEMENT__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return CorePackage.MODEL_ELEMENT__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return CorePackage.MODEL_ELEMENT__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return CorePackage.MODEL_ELEMENT__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return CorePackage.MODEL_ELEMENT__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return CorePackage.MODEL_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return CorePackage.MODEL_ELEMENT__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return CorePackage.MODEL_ELEMENT__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return CorePackage.MODEL_ELEMENT__CURRENT;
				default: return -1;
			}
		}
		return super.eDerivedStructuralFeatureID(baseFeatureID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int eDerivedOperationID(int baseOperationID, Class<?> baseClass) {
		if (baseClass == Named.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == NamedElement.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == AbstractModelElement.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == DimensionCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return CorePackage.MODEL_ELEMENT___GET_ALL_WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (baseOperationID) {
				case AccountingPackage.LEDGER___BALANCE__STRING_COMMODITY_LOCALDATE: return CorePackage.MODEL_ELEMENT___BALANCE__STRING_COMMODITY_LOCALDATE;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseOperationID) {
				case RequirementPackage.SATISFIER___GET_SATISFACTIONS: return CorePackage.MODEL_ELEMENT___GET_SATISFACTIONS;
				case RequirementPackage.SATISFIER___GET_ALL_REQUIREMENTS: return CorePackage.MODEL_ELEMENT___GET_ALL_REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == Comparand.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == VariableElement.class) {
			switch (baseOperationID) {
				case BindingPackage.VARIABLE_ELEMENT___GET_CURRENT_BINDINGS: return CorePackage.MODEL_ELEMENT___GET_CURRENT_BINDINGS;
				case BindingPackage.VARIABLE_ELEMENT___GET_OPEN_VARIATION_POINTS: return CorePackage.MODEL_ELEMENT___GET_OPEN_VARIATION_POINTS;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		return super.eDerivedOperationID(baseOperationID, baseClass);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case CorePackage.MODEL_ELEMENT___GET_CURRENT_BINDINGS:
				return getCurrentBindings();
			case CorePackage.MODEL_ELEMENT___GET_OPEN_VARIATION_POINTS:
				return getOpenVariationPoints();
			case CorePackage.MODEL_ELEMENT___GET_SATISFACTIONS:
				return getSatisfactions();
			case CorePackage.MODEL_ELEMENT___GET_ALL_REQUIREMENTS:
				return getAllRequirements();
			case CorePackage.MODEL_ELEMENT___BALANCE__STRING_COMMODITY_LOCALDATE:
				return balance((String)arguments.get(0), (Commodity)arguments.get(1), (LocalDate)arguments.get(2));
			case CorePackage.MODEL_ELEMENT___GET_ALL_WORK:
				return getAllWork();
		}
		return super.eInvoke(operationID, arguments);
	}

} //ModelElementImpl
