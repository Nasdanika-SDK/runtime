/**
 */
package org.nasdanika.sdk.runtime.models.diagram.impl;

import java.lang.reflect.InvocationTargetException;

import java.math.BigDecimal;

import java.time.LocalDate;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.EMap;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog;

import org.nasdanika.sdk.runtime.models.core.base.Attributed;
import org.nasdanika.sdk.runtime.models.core.base.BasePackage;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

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

import org.nasdanika.sdk.runtime.models.diagram.DiagramElement;
import org.nasdanika.sdk.runtime.models.diagram.DiagramPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Element</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getAttributes <em>Attributes</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getRequirements <em>Requirements</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getDimensions <em>Dimensions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getCommodities <em>Commodities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getAccounts <em>Accounts</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getSources <em>Sources</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getCurrency <em>Currency</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getEntryLifecycles <em>Entry Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getActors <em>Actors</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getSemanticElements <em>Semantic Elements</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.diagram.impl.DiagramElementImpl#getChildren <em>Children</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class DiagramElementImpl extends NamedElementImpl implements DiagramElement {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected DiagramElementImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DiagramPackage.Literals.DIAGRAM_ELEMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EMap<String, String> getAttributes() {
		return (EMap<String, String>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__ATTRIBUTES, BasePackage.Literals.ATTRIBUTED__ATTRIBUTES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractRequirement> getRequirements() {
		return (EList<AbstractRequirement>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS, RequirementPackage.Literals.SATISFIER__REQUIREMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractDimension> getDimensions() {
		return (EList<AbstractDimension>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__DIMENSIONS, OccupancyPackage.Literals.DIMENSION_CATALOG__DIMENSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCommodity> getCommodities() {
		return (EList<AbstractCommodity>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES, AccountingPackage.Literals.COMMODITY_CATALOG__COMMODITIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractAccount> getAccounts() {
		return (EList<AbstractAccount>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS, AccountingPackage.Literals.ACCOUNT_CATALOG__ACCOUNTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractSource> getSources() {
		return (EList<AbstractSource>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__SOURCES, AccountingPackage.Literals.SOURCE_CATALOG__SOURCES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getCurrency() {
		return (Commodity)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity basicGetCurrency() {
		return (Commodity)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCurrency(Commodity newCurrency) {
		eDynamicSet(DiagramPackage.DIAGRAM_ELEMENT__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, newCurrency);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getEntryLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__ENTRY_LIFECYCLES, AccountingPackage.Literals.LEDGER__ENTRY_LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActor> getActors() {
		return (EList<AbstractActor>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__ACTORS, AccountingPackage.Literals.LEDGER__ACTORS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EObject> getSemanticElements() {
		return (EList<EObject>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__SEMANTIC_ELEMENTS, DiagramPackage.Literals.DIAGRAM_ELEMENT__SEMANTIC_ELEMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<DiagramElement> getChildren() {
		return (EList<DiagramElement>)eDynamicGet(DiagramPackage.DIAGRAM_ELEMENT__CHILDREN, DiagramPackage.Literals.DIAGRAM_ELEMENT__CHILDREN, true, true);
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
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRequirements()).basicAdd(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCommodities()).basicAdd(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAccounts()).basicAdd(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__SOURCES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getSources()).basicAdd(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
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
			case DiagramPackage.DIAGRAM_ELEMENT__ATTRIBUTES:
				return ((InternalEList<?>)getAttributes()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS:
				return ((InternalEList<?>)getRequirements()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__DIMENSIONS:
				return ((InternalEList<?>)getDimensions()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES:
				return ((InternalEList<?>)getCommodities()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS:
				return ((InternalEList<?>)getAccounts()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__SOURCES:
				return ((InternalEList<?>)getSources()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__ENTRY_LIFECYCLES:
				return ((InternalEList<?>)getEntryLifecycles()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__ACTORS:
				return ((InternalEList<?>)getActors()).basicRemove(otherEnd, msgs);
			case DiagramPackage.DIAGRAM_ELEMENT__CHILDREN:
				return ((InternalEList<?>)getChildren()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case DiagramPackage.DIAGRAM_ELEMENT__ATTRIBUTES:
				if (coreType) return getAttributes();
				else return getAttributes().map();
			case DiagramPackage.DIAGRAM_ELEMENT__ROLES:
				return getRoles();
			case DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES:
				return getOccupancies();
			case DiagramPackage.DIAGRAM_ELEMENT__ACCESS_CONTROL:
				return getAccessControl();
			case DiagramPackage.DIAGRAM_ELEMENT__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case DiagramPackage.DIAGRAM_ELEMENT__VARIANT_FEATURES:
				return getVariantFeatures();
			case DiagramPackage.DIAGRAM_ELEMENT__SIGNATURES:
				return getSignatures();
			case DiagramPackage.DIAGRAM_ELEMENT__LIFECYCLES:
				return getLifecycles();
			case DiagramPackage.DIAGRAM_ELEMENT__SOJOURNS:
				return getSojourns();
			case DiagramPackage.DIAGRAM_ELEMENT__CURRENT:
				return getCurrent();
			case DiagramPackage.DIAGRAM_ELEMENT__KINDS:
				return getKinds();
			case DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS:
				return getRelationships();
			case DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS:
				return getRequirements();
			case DiagramPackage.DIAGRAM_ELEMENT__DIMENSIONS:
				return getDimensions();
			case DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES:
				return getCommodities();
			case DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS:
				return getAccounts();
			case DiagramPackage.DIAGRAM_ELEMENT__SOURCES:
				return getSources();
			case DiagramPackage.DIAGRAM_ELEMENT__WORK:
				return getWork();
			case DiagramPackage.DIAGRAM_ELEMENT__CURRENCY:
				if (resolve) return getCurrency();
				return basicGetCurrency();
			case DiagramPackage.DIAGRAM_ELEMENT__ENTRY_LIFECYCLES:
				return getEntryLifecycles();
			case DiagramPackage.DIAGRAM_ELEMENT__ACTORS:
				return getActors();
			case DiagramPackage.DIAGRAM_ELEMENT__SEMANTIC_ELEMENTS:
				return getSemanticElements();
			case DiagramPackage.DIAGRAM_ELEMENT__CHILDREN:
				return getChildren();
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
			case DiagramPackage.DIAGRAM_ELEMENT__ATTRIBUTES:
				((EStructuralFeature.Setting)getAttributes()).set(newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS:
				getRequirements().clear();
				getRequirements().addAll((Collection<? extends AbstractRequirement>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__DIMENSIONS:
				getDimensions().clear();
				getDimensions().addAll((Collection<? extends AbstractDimension>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES:
				getCommodities().clear();
				getCommodities().addAll((Collection<? extends AbstractCommodity>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS:
				getAccounts().clear();
				getAccounts().addAll((Collection<? extends AbstractAccount>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__SOURCES:
				getSources().clear();
				getSources().addAll((Collection<? extends AbstractSource>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__CURRENCY:
				setCurrency((Commodity)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				getEntryLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ACTORS:
				getActors().clear();
				getActors().addAll((Collection<? extends AbstractActor>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__SEMANTIC_ELEMENTS:
				getSemanticElements().clear();
				getSemanticElements().addAll((Collection<? extends EObject>)newValue);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__CHILDREN:
				getChildren().clear();
				getChildren().addAll((Collection<? extends DiagramElement>)newValue);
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
			case DiagramPackage.DIAGRAM_ELEMENT__ATTRIBUTES:
				getAttributes().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ROLES:
				getRoles().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__SIGNATURES:
				getSignatures().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__LIFECYCLES:
				getLifecycles().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__SOJOURNS:
				getSojourns().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__KINDS:
				getKinds().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS:
				getRequirements().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__DIMENSIONS:
				getDimensions().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES:
				getCommodities().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS:
				getAccounts().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__SOURCES:
				getSources().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__WORK:
				getWork().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__CURRENCY:
				setCurrency((Commodity)null);
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__ACTORS:
				getActors().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__SEMANTIC_ELEMENTS:
				getSemanticElements().clear();
				return;
			case DiagramPackage.DIAGRAM_ELEMENT__CHILDREN:
				getChildren().clear();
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
			case DiagramPackage.DIAGRAM_ELEMENT__ATTRIBUTES:
				return !getAttributes().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__ROLES:
				return !getRoles().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__SIGNATURES:
				return !getSignatures().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__SOJOURNS:
				return !getSojourns().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__CURRENT:
				return !getCurrent().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__KINDS:
				return !getKinds().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS:
				return !getRequirements().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__DIMENSIONS:
				return !getDimensions().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES:
				return !getCommodities().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS:
				return !getAccounts().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__SOURCES:
				return !getSources().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__WORK:
				return !getWork().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__CURRENCY:
				return basicGetCurrency() != null;
			case DiagramPackage.DIAGRAM_ELEMENT__ENTRY_LIFECYCLES:
				return !getEntryLifecycles().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__ACTORS:
				return !getActors().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__SEMANTIC_ELEMENTS:
				return !getSemanticElements().isEmpty();
			case DiagramPackage.DIAGRAM_ELEMENT__CHILDREN:
				return !getChildren().isEmpty();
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
		if (baseClass == Attributed.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__ATTRIBUTES: return BasePackage.ATTRIBUTED__ATTRIBUTES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case DiagramPackage.DIAGRAM_ELEMENT__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case DiagramPackage.DIAGRAM_ELEMENT__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case DiagramPackage.DIAGRAM_ELEMENT__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case DiagramPackage.DIAGRAM_ELEMENT__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS: return RequirementPackage.SATISFIER__REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == DimensionCatalog.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__DIMENSIONS: return OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES: return AccountingPackage.COMMODITY_CATALOG__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS: return AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__SOURCES: return AccountingPackage.SOURCE_CATALOG__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__WORK: return WorkPackage.WORKABLE__WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (derivedFeatureID) {
				case DiagramPackage.DIAGRAM_ELEMENT__CURRENCY: return AccountingPackage.LEDGER__CURRENCY;
				case DiagramPackage.DIAGRAM_ELEMENT__ENTRY_LIFECYCLES: return AccountingPackage.LEDGER__ENTRY_LIFECYCLES;
				case DiagramPackage.DIAGRAM_ELEMENT__ACTORS: return AccountingPackage.LEDGER__ACTORS;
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
		if (baseClass == Attributed.class) {
			switch (baseFeatureID) {
				case BasePackage.ATTRIBUTED__ATTRIBUTES: return DiagramPackage.DIAGRAM_ELEMENT__ATTRIBUTES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return DiagramPackage.DIAGRAM_ELEMENT__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return DiagramPackage.DIAGRAM_ELEMENT__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return DiagramPackage.DIAGRAM_ELEMENT__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return DiagramPackage.DIAGRAM_ELEMENT__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return DiagramPackage.DIAGRAM_ELEMENT__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return DiagramPackage.DIAGRAM_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return DiagramPackage.DIAGRAM_ELEMENT__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return DiagramPackage.DIAGRAM_ELEMENT__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return DiagramPackage.DIAGRAM_ELEMENT__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return DiagramPackage.DIAGRAM_ELEMENT__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return DiagramPackage.DIAGRAM_ELEMENT__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseFeatureID) {
				case RequirementPackage.SATISFIER__REQUIREMENTS: return DiagramPackage.DIAGRAM_ELEMENT__REQUIREMENTS;
				default: return -1;
			}
		}
		if (baseClass == DimensionCatalog.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS: return DiagramPackage.DIAGRAM_ELEMENT__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.COMMODITY_CATALOG__COMMODITIES: return DiagramPackage.DIAGRAM_ELEMENT__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS: return DiagramPackage.DIAGRAM_ELEMENT__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.SOURCE_CATALOG__SOURCES: return DiagramPackage.DIAGRAM_ELEMENT__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return DiagramPackage.DIAGRAM_ELEMENT__WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (baseFeatureID) {
				case AccountingPackage.LEDGER__CURRENCY: return DiagramPackage.DIAGRAM_ELEMENT__CURRENCY;
				case AccountingPackage.LEDGER__ENTRY_LIFECYCLES: return DiagramPackage.DIAGRAM_ELEMENT__ENTRY_LIFECYCLES;
				case AccountingPackage.LEDGER__ACTORS: return DiagramPackage.DIAGRAM_ELEMENT__ACTORS;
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
		if (baseClass == Attributed.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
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
		if (baseClass == Kinded.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseOperationID) {
				case RequirementPackage.SATISFIER___GET_SATISFACTIONS: return DiagramPackage.DIAGRAM_ELEMENT___GET_SATISFACTIONS;
				case RequirementPackage.SATISFIER___GET_ALL_REQUIREMENTS: return DiagramPackage.DIAGRAM_ELEMENT___GET_ALL_REQUIREMENTS;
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
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return DiagramPackage.DIAGRAM_ELEMENT___GET_ALL_WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (baseOperationID) {
				case AccountingPackage.LEDGER___BALANCE__STRING_COMMODITY_LOCALDATE: return DiagramPackage.DIAGRAM_ELEMENT___BALANCE__STRING_COMMODITY_LOCALDATE;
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
			case DiagramPackage.DIAGRAM_ELEMENT___BALANCE__STRING_COMMODITY_LOCALDATE:
				return balance((String)arguments.get(0), (Commodity)arguments.get(1), (LocalDate)arguments.get(2));
			case DiagramPackage.DIAGRAM_ELEMENT___GET_ALL_WORK:
				return getAllWork();
			case DiagramPackage.DIAGRAM_ELEMENT___GET_SATISFACTIONS:
				return getSatisfactions();
			case DiagramPackage.DIAGRAM_ELEMENT___GET_ALL_REQUIREMENTS:
				return getAllRequirements();
		}
		return super.eInvoke(operationID, arguments);
	}

} //DiagramElementImpl
