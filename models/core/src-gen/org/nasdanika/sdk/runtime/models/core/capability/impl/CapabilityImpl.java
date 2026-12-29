/**
 */
package org.nasdanika.sdk.runtime.models.core.capability.impl;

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

import org.nasdanika.sdk.runtime.models.core.accounting.AbstractAccount;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractCommodity;
import org.nasdanika.sdk.runtime.models.core.accounting.AbstractSource;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.CommodityCatalog;
import org.nasdanika.sdk.runtime.models.core.accounting.Ledger;
import org.nasdanika.sdk.runtime.models.core.accounting.SourceCatalog;

import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapability;
import org.nasdanika.sdk.runtime.models.core.capability.AbstractCapabilityProvider;
import org.nasdanika.sdk.runtime.models.core.capability.Capability;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityCatalog;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityDependency;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityPackage;
import org.nasdanika.sdk.runtime.models.core.capability.CapabilityProviderCatalog;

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
 * An implementation of the model object '<em><b>Capability</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getCapabilities <em>Capabilities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getProviders <em>Providers</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getRelationships <em>Relationships</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getRequirements <em>Requirements</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getVariationPoints <em>Variation Points</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getAnalyses <em>Analyses</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getBindings <em>Bindings</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getKinds <em>Kinds</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getDimensions <em>Dimensions</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getCommodities <em>Commodities</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getAccounts <em>Accounts</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getSources <em>Sources</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getRoles <em>Roles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getCurrency <em>Currency</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getEntryLifecycles <em>Entry Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.capability.impl.CapabilityImpl#getActors <em>Actors</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CapabilityImpl extends AbstractCapabilityImpl implements Capability {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CapabilityImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return CapabilityPackage.Literals.CAPABILITY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCapability> getCapabilities() {
		return (EList<AbstractCapability>)eDynamicGet(CapabilityPackage.CAPABILITY__CAPABILITIES, CapabilityPackage.Literals.CAPABILITY_CATALOG__CAPABILITIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCapabilityProvider> getProviders() {
		return (EList<AbstractCapabilityProvider>)eDynamicGet(CapabilityPackage.CAPABILITY__PROVIDERS, CapabilityPackage.Literals.CAPABILITY_PROVIDER_CATALOG__PROVIDERS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Relationship> getRelationships() {
		return (EList<Relationship>)eDynamicGet(CapabilityPackage.CAPABILITY__RELATIONSHIPS, RelatedPackage.Literals.RELATED__RELATIONSHIPS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractRequirement> getRequirements() {
		return (EList<AbstractRequirement>)eDynamicGet(CapabilityPackage.CAPABILITY__REQUIREMENTS, RequirementPackage.Literals.SATISFIER__REQUIREMENTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariationPoint> getVariationPoints() {
		return (EList<VariationPoint>)eDynamicGet(CapabilityPackage.CAPABILITY__VARIATION_POINTS, BindingPackage.Literals.VARIABLE_ELEMENT__VARIATION_POINTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Analysis> getAnalyses() {
		return (EList<Analysis>)eDynamicGet(CapabilityPackage.CAPABILITY__ANALYSES, BindingPackage.Literals.VARIABLE_ELEMENT__ANALYSES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Binding> getBindings() {
		return (EList<Binding>)eDynamicGet(CapabilityPackage.CAPABILITY__BINDINGS, BindingPackage.Literals.VARIABLE_ELEMENT__BINDINGS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractKind> getKinds() {
		return (EList<AbstractKind>)eDynamicGet(CapabilityPackage.CAPABILITY__KINDS, KindPackage.Literals.KINDED__KINDS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(CapabilityPackage.CAPABILITY__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(CapabilityPackage.CAPABILITY__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(CapabilityPackage.CAPABILITY__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(CapabilityPackage.CAPABILITY__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(CapabilityPackage.CAPABILITY__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(CapabilityPackage.CAPABILITY__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(CapabilityPackage.CAPABILITY__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public EList<AbstractDimension> getDimensions() {
		return (EList<AbstractDimension>)eDynamicGet(CapabilityPackage.CAPABILITY__DIMENSIONS, OccupancyPackage.Literals.DIMENSION_CATALOG__DIMENSIONS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractCommodity> getCommodities() {
		return (EList<AbstractCommodity>)eDynamicGet(CapabilityPackage.CAPABILITY__COMMODITIES, AccountingPackage.Literals.COMMODITY_CATALOG__COMMODITIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractAccount> getAccounts() {
		return (EList<AbstractAccount>)eDynamicGet(CapabilityPackage.CAPABILITY__ACCOUNTS, AccountingPackage.Literals.ACCOUNT_CATALOG__ACCOUNTS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractSource> getSources() {
		return (EList<AbstractSource>)eDynamicGet(CapabilityPackage.CAPABILITY__SOURCES, AccountingPackage.Literals.SOURCE_CATALOG__SOURCES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Role> getRoles() {
		return (EList<Role>)eDynamicGet(CapabilityPackage.CAPABILITY__ROLES, RolePackage.Literals.UNDERGOER__ROLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(CapabilityPackage.CAPABILITY__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getCurrency() {
		return (Commodity)eDynamicGet(CapabilityPackage.CAPABILITY__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity basicGetCurrency() {
		return (Commodity)eDynamicGet(CapabilityPackage.CAPABILITY__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCurrency(Commodity newCurrency) {
		eDynamicSet(CapabilityPackage.CAPABILITY__CURRENCY, AccountingPackage.Literals.LEDGER__CURRENCY, newCurrency);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getEntryLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(CapabilityPackage.CAPABILITY__ENTRY_LIFECYCLES, AccountingPackage.Literals.LEDGER__ENTRY_LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AbstractActor> getActors() {
		return (EList<AbstractActor>)eDynamicGet(CapabilityPackage.CAPABILITY__ACTORS, AccountingPackage.Literals.LEDGER__ACTORS, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EList<CapabilityDependency> getDependencies() {
		return org.nasdanika.sdk.runtime.models.core.util.CapabilitySupport.getDependencies(this);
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
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case CapabilityPackage.CAPABILITY__CAPABILITIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCapabilities()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__PROVIDERS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getProviders()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__RELATIONSHIPS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRelationships()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__REQUIREMENTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getRequirements()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__VARIATION_POINTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getVariationPoints()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__COMMODITIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getCommodities()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__ACCOUNTS:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getAccounts()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__SOURCES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getSources()).basicAdd(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__WORK:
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
			case CapabilityPackage.CAPABILITY__CAPABILITIES:
				return ((InternalEList<?>)getCapabilities()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__PROVIDERS:
				return ((InternalEList<?>)getProviders()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__RELATIONSHIPS:
				return ((InternalEList<?>)getRelationships()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__REQUIREMENTS:
				return ((InternalEList<?>)getRequirements()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__VARIATION_POINTS:
				return ((InternalEList<?>)getVariationPoints()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__ANALYSES:
				return ((InternalEList<?>)getAnalyses()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__BINDINGS:
				return ((InternalEList<?>)getBindings()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__KINDS:
				return ((InternalEList<?>)getKinds()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__DIMENSIONS:
				return ((InternalEList<?>)getDimensions()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__COMMODITIES:
				return ((InternalEList<?>)getCommodities()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__ACCOUNTS:
				return ((InternalEList<?>)getAccounts()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__SOURCES:
				return ((InternalEList<?>)getSources()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__ROLES:
				return ((InternalEList<?>)getRoles()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__ENTRY_LIFECYCLES:
				return ((InternalEList<?>)getEntryLifecycles()).basicRemove(otherEnd, msgs);
			case CapabilityPackage.CAPABILITY__ACTORS:
				return ((InternalEList<?>)getActors()).basicRemove(otherEnd, msgs);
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
			case CapabilityPackage.CAPABILITY__CAPABILITIES:
				return getCapabilities();
			case CapabilityPackage.CAPABILITY__PROVIDERS:
				return getProviders();
			case CapabilityPackage.CAPABILITY__RELATIONSHIPS:
				return getRelationships();
			case CapabilityPackage.CAPABILITY__REQUIREMENTS:
				return getRequirements();
			case CapabilityPackage.CAPABILITY__VARIATION_POINTS:
				return getVariationPoints();
			case CapabilityPackage.CAPABILITY__ANALYSES:
				return getAnalyses();
			case CapabilityPackage.CAPABILITY__BINDINGS:
				return getBindings();
			case CapabilityPackage.CAPABILITY__KINDS:
				return getKinds();
			case CapabilityPackage.CAPABILITY__OCCUPANCIES:
				return getOccupancies();
			case CapabilityPackage.CAPABILITY__ACCESS_CONTROL:
				return getAccessControl();
			case CapabilityPackage.CAPABILITY__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case CapabilityPackage.CAPABILITY__VARIANT_FEATURES:
				return getVariantFeatures();
			case CapabilityPackage.CAPABILITY__SIGNATURES:
				return getSignatures();
			case CapabilityPackage.CAPABILITY__LIFECYCLES:
				return getLifecycles();
			case CapabilityPackage.CAPABILITY__SOJOURNS:
				return getSojourns();
			case CapabilityPackage.CAPABILITY__CURRENT:
				return getCurrent();
			case CapabilityPackage.CAPABILITY__DIMENSIONS:
				return getDimensions();
			case CapabilityPackage.CAPABILITY__COMMODITIES:
				return getCommodities();
			case CapabilityPackage.CAPABILITY__ACCOUNTS:
				return getAccounts();
			case CapabilityPackage.CAPABILITY__SOURCES:
				return getSources();
			case CapabilityPackage.CAPABILITY__ROLES:
				return getRoles();
			case CapabilityPackage.CAPABILITY__WORK:
				return getWork();
			case CapabilityPackage.CAPABILITY__CURRENCY:
				if (resolve) return getCurrency();
				return basicGetCurrency();
			case CapabilityPackage.CAPABILITY__ENTRY_LIFECYCLES:
				return getEntryLifecycles();
			case CapabilityPackage.CAPABILITY__ACTORS:
				return getActors();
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
			case CapabilityPackage.CAPABILITY__CAPABILITIES:
				getCapabilities().clear();
				getCapabilities().addAll((Collection<? extends AbstractCapability>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__PROVIDERS:
				getProviders().clear();
				getProviders().addAll((Collection<? extends AbstractCapabilityProvider>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__RELATIONSHIPS:
				getRelationships().clear();
				getRelationships().addAll((Collection<? extends Relationship>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__REQUIREMENTS:
				getRequirements().clear();
				getRequirements().addAll((Collection<? extends AbstractRequirement>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__VARIATION_POINTS:
				getVariationPoints().clear();
				getVariationPoints().addAll((Collection<? extends VariationPoint>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__ANALYSES:
				getAnalyses().clear();
				getAnalyses().addAll((Collection<? extends Analysis>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__BINDINGS:
				getBindings().clear();
				getBindings().addAll((Collection<? extends Binding>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__KINDS:
				getKinds().clear();
				getKinds().addAll((Collection<? extends AbstractKind>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__DIMENSIONS:
				getDimensions().clear();
				getDimensions().addAll((Collection<? extends AbstractDimension>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__COMMODITIES:
				getCommodities().clear();
				getCommodities().addAll((Collection<? extends AbstractCommodity>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__ACCOUNTS:
				getAccounts().clear();
				getAccounts().addAll((Collection<? extends AbstractAccount>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__SOURCES:
				getSources().clear();
				getSources().addAll((Collection<? extends AbstractSource>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__ROLES:
				getRoles().clear();
				getRoles().addAll((Collection<? extends Role>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__CURRENCY:
				setCurrency((Commodity)newValue);
				return;
			case CapabilityPackage.CAPABILITY__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				getEntryLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case CapabilityPackage.CAPABILITY__ACTORS:
				getActors().clear();
				getActors().addAll((Collection<? extends AbstractActor>)newValue);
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
			case CapabilityPackage.CAPABILITY__CAPABILITIES:
				getCapabilities().clear();
				return;
			case CapabilityPackage.CAPABILITY__PROVIDERS:
				getProviders().clear();
				return;
			case CapabilityPackage.CAPABILITY__RELATIONSHIPS:
				getRelationships().clear();
				return;
			case CapabilityPackage.CAPABILITY__REQUIREMENTS:
				getRequirements().clear();
				return;
			case CapabilityPackage.CAPABILITY__VARIATION_POINTS:
				getVariationPoints().clear();
				return;
			case CapabilityPackage.CAPABILITY__ANALYSES:
				getAnalyses().clear();
				return;
			case CapabilityPackage.CAPABILITY__BINDINGS:
				getBindings().clear();
				return;
			case CapabilityPackage.CAPABILITY__KINDS:
				getKinds().clear();
				return;
			case CapabilityPackage.CAPABILITY__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case CapabilityPackage.CAPABILITY__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case CapabilityPackage.CAPABILITY__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case CapabilityPackage.CAPABILITY__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case CapabilityPackage.CAPABILITY__SIGNATURES:
				getSignatures().clear();
				return;
			case CapabilityPackage.CAPABILITY__LIFECYCLES:
				getLifecycles().clear();
				return;
			case CapabilityPackage.CAPABILITY__SOJOURNS:
				getSojourns().clear();
				return;
			case CapabilityPackage.CAPABILITY__DIMENSIONS:
				getDimensions().clear();
				return;
			case CapabilityPackage.CAPABILITY__COMMODITIES:
				getCommodities().clear();
				return;
			case CapabilityPackage.CAPABILITY__ACCOUNTS:
				getAccounts().clear();
				return;
			case CapabilityPackage.CAPABILITY__SOURCES:
				getSources().clear();
				return;
			case CapabilityPackage.CAPABILITY__ROLES:
				getRoles().clear();
				return;
			case CapabilityPackage.CAPABILITY__WORK:
				getWork().clear();
				return;
			case CapabilityPackage.CAPABILITY__CURRENCY:
				setCurrency((Commodity)null);
				return;
			case CapabilityPackage.CAPABILITY__ENTRY_LIFECYCLES:
				getEntryLifecycles().clear();
				return;
			case CapabilityPackage.CAPABILITY__ACTORS:
				getActors().clear();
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
			case CapabilityPackage.CAPABILITY__CAPABILITIES:
				return !getCapabilities().isEmpty();
			case CapabilityPackage.CAPABILITY__PROVIDERS:
				return !getProviders().isEmpty();
			case CapabilityPackage.CAPABILITY__RELATIONSHIPS:
				return !getRelationships().isEmpty();
			case CapabilityPackage.CAPABILITY__REQUIREMENTS:
				return !getRequirements().isEmpty();
			case CapabilityPackage.CAPABILITY__VARIATION_POINTS:
				return !getVariationPoints().isEmpty();
			case CapabilityPackage.CAPABILITY__ANALYSES:
				return !getAnalyses().isEmpty();
			case CapabilityPackage.CAPABILITY__BINDINGS:
				return !getBindings().isEmpty();
			case CapabilityPackage.CAPABILITY__KINDS:
				return !getKinds().isEmpty();
			case CapabilityPackage.CAPABILITY__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case CapabilityPackage.CAPABILITY__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case CapabilityPackage.CAPABILITY__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case CapabilityPackage.CAPABILITY__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case CapabilityPackage.CAPABILITY__SIGNATURES:
				return !getSignatures().isEmpty();
			case CapabilityPackage.CAPABILITY__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case CapabilityPackage.CAPABILITY__SOJOURNS:
				return !getSojourns().isEmpty();
			case CapabilityPackage.CAPABILITY__CURRENT:
				return !getCurrent().isEmpty();
			case CapabilityPackage.CAPABILITY__DIMENSIONS:
				return !getDimensions().isEmpty();
			case CapabilityPackage.CAPABILITY__COMMODITIES:
				return !getCommodities().isEmpty();
			case CapabilityPackage.CAPABILITY__ACCOUNTS:
				return !getAccounts().isEmpty();
			case CapabilityPackage.CAPABILITY__SOURCES:
				return !getSources().isEmpty();
			case CapabilityPackage.CAPABILITY__ROLES:
				return !getRoles().isEmpty();
			case CapabilityPackage.CAPABILITY__WORK:
				return !getWork().isEmpty();
			case CapabilityPackage.CAPABILITY__CURRENCY:
				return basicGetCurrency() != null;
			case CapabilityPackage.CAPABILITY__ENTRY_LIFECYCLES:
				return !getEntryLifecycles().isEmpty();
			case CapabilityPackage.CAPABILITY__ACTORS:
				return !getActors().isEmpty();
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
		if (baseClass == CapabilityCatalog.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__CAPABILITIES: return CapabilityPackage.CAPABILITY_CATALOG__CAPABILITIES;
				default: return -1;
			}
		}
		if (baseClass == CapabilityProviderCatalog.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__PROVIDERS: return CapabilityPackage.CAPABILITY_PROVIDER_CATALOG__PROVIDERS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__RELATIONSHIPS: return RelatedPackage.RELATED__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__REQUIREMENTS: return RequirementPackage.SATISFIER__REQUIREMENTS;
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
				case CapabilityPackage.CAPABILITY__VARIATION_POINTS: return BindingPackage.VARIABLE_ELEMENT__VARIATION_POINTS;
				case CapabilityPackage.CAPABILITY__ANALYSES: return BindingPackage.VARIABLE_ELEMENT__ANALYSES;
				case CapabilityPackage.CAPABILITY__BINDINGS: return BindingPackage.VARIABLE_ELEMENT__BINDINGS;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__KINDS: return KindPackage.KINDED__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case CapabilityPackage.CAPABILITY__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case CapabilityPackage.CAPABILITY__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case CapabilityPackage.CAPABILITY__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case CapabilityPackage.CAPABILITY__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == DimensionCatalog.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__DIMENSIONS: return OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__COMMODITIES: return AccountingPackage.COMMODITY_CATALOG__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__ACCOUNTS: return AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__SOURCES: return AccountingPackage.SOURCE_CATALOG__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__ROLES: return RolePackage.UNDERGOER__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__WORK: return WorkPackage.WORKABLE__WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (derivedFeatureID) {
				case CapabilityPackage.CAPABILITY__CURRENCY: return AccountingPackage.LEDGER__CURRENCY;
				case CapabilityPackage.CAPABILITY__ENTRY_LIFECYCLES: return AccountingPackage.LEDGER__ENTRY_LIFECYCLES;
				case CapabilityPackage.CAPABILITY__ACTORS: return AccountingPackage.LEDGER__ACTORS;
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
		if (baseClass == CapabilityCatalog.class) {
			switch (baseFeatureID) {
				case CapabilityPackage.CAPABILITY_CATALOG__CAPABILITIES: return CapabilityPackage.CAPABILITY__CAPABILITIES;
				default: return -1;
			}
		}
		if (baseClass == CapabilityProviderCatalog.class) {
			switch (baseFeatureID) {
				case CapabilityPackage.CAPABILITY_PROVIDER_CATALOG__PROVIDERS: return CapabilityPackage.CAPABILITY__PROVIDERS;
				default: return -1;
			}
		}
		if (baseClass == Related.class) {
			switch (baseFeatureID) {
				case RelatedPackage.RELATED__RELATIONSHIPS: return CapabilityPackage.CAPABILITY__RELATIONSHIPS;
				default: return -1;
			}
		}
		if (baseClass == Satisfier.class) {
			switch (baseFeatureID) {
				case RequirementPackage.SATISFIER__REQUIREMENTS: return CapabilityPackage.CAPABILITY__REQUIREMENTS;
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
				case BindingPackage.VARIABLE_ELEMENT__VARIATION_POINTS: return CapabilityPackage.CAPABILITY__VARIATION_POINTS;
				case BindingPackage.VARIABLE_ELEMENT__ANALYSES: return CapabilityPackage.CAPABILITY__ANALYSES;
				case BindingPackage.VARIABLE_ELEMENT__BINDINGS: return CapabilityPackage.CAPABILITY__BINDINGS;
				default: return -1;
			}
		}
		if (baseClass == Kinded.class) {
			switch (baseFeatureID) {
				case KindPackage.KINDED__KINDS: return CapabilityPackage.CAPABILITY__KINDS;
				default: return -1;
			}
		}
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return CapabilityPackage.CAPABILITY__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return CapabilityPackage.CAPABILITY__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return CapabilityPackage.CAPABILITY__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return CapabilityPackage.CAPABILITY__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return CapabilityPackage.CAPABILITY__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return CapabilityPackage.CAPABILITY__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return CapabilityPackage.CAPABILITY__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return CapabilityPackage.CAPABILITY__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == DimensionCatalog.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.DIMENSION_CATALOG__DIMENSIONS: return CapabilityPackage.CAPABILITY__DIMENSIONS;
				default: return -1;
			}
		}
		if (baseClass == CommodityCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.COMMODITY_CATALOG__COMMODITIES: return CapabilityPackage.CAPABILITY__COMMODITIES;
				default: return -1;
			}
		}
		if (baseClass == AccountCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.ACCOUNT_CATALOG__ACCOUNTS: return CapabilityPackage.CAPABILITY__ACCOUNTS;
				default: return -1;
			}
		}
		if (baseClass == SourceCatalog.class) {
			switch (baseFeatureID) {
				case AccountingPackage.SOURCE_CATALOG__SOURCES: return CapabilityPackage.CAPABILITY__SOURCES;
				default: return -1;
			}
		}
		if (baseClass == Undergoer.class) {
			switch (baseFeatureID) {
				case RolePackage.UNDERGOER__ROLES: return CapabilityPackage.CAPABILITY__ROLES;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return CapabilityPackage.CAPABILITY__WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (baseFeatureID) {
				case AccountingPackage.LEDGER__CURRENCY: return CapabilityPackage.CAPABILITY__CURRENCY;
				case AccountingPackage.LEDGER__ENTRY_LIFECYCLES: return CapabilityPackage.CAPABILITY__ENTRY_LIFECYCLES;
				case AccountingPackage.LEDGER__ACTORS: return CapabilityPackage.CAPABILITY__ACTORS;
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
		if (baseClass == CapabilityCatalog.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == CapabilityProviderCatalog.class) {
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
				case RequirementPackage.SATISFIER___GET_SATISFACTIONS: return CapabilityPackage.CAPABILITY___GET_SATISFACTIONS;
				case RequirementPackage.SATISFIER___GET_ALL_REQUIREMENTS: return CapabilityPackage.CAPABILITY___GET_ALL_REQUIREMENTS;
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
				case BindingPackage.VARIABLE_ELEMENT___GET_CURRENT_BINDINGS: return CapabilityPackage.CAPABILITY___GET_CURRENT_BINDINGS;
				case BindingPackage.VARIABLE_ELEMENT___GET_OPEN_VARIATION_POINTS: return CapabilityPackage.CAPABILITY___GET_OPEN_VARIATION_POINTS;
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
				case WorkPackage.WORKABLE___GET_ALL_WORK: return CapabilityPackage.CAPABILITY___GET_ALL_WORK;
				default: return -1;
			}
		}
		if (baseClass == Ledger.class) {
			switch (baseOperationID) {
				case AccountingPackage.LEDGER___BALANCE__STRING_COMMODITY_LOCALDATE: return CapabilityPackage.CAPABILITY___BALANCE__STRING_COMMODITY_LOCALDATE;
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
			case CapabilityPackage.CAPABILITY___GET_DEPENDENCIES:
				return getDependencies();
			case CapabilityPackage.CAPABILITY___BALANCE__STRING_COMMODITY_LOCALDATE:
				return balance((String)arguments.get(0), (Commodity)arguments.get(1), (LocalDate)arguments.get(2));
			case CapabilityPackage.CAPABILITY___GET_ALL_WORK:
				return getAllWork();
			case CapabilityPackage.CAPABILITY___GET_CURRENT_BINDINGS:
				return getCurrentBindings();
			case CapabilityPackage.CAPABILITY___GET_OPEN_VARIATION_POINTS:
				return getOpenVariationPoints();
			case CapabilityPackage.CAPABILITY___GET_SATISFACTIONS:
				return getSatisfactions();
			case CapabilityPackage.CAPABILITY___GET_ALL_REQUIREMENTS:
				return getAllRequirements();
		}
		return super.eInvoke(operationID, arguments);
	}

} //CapabilityImpl
