/**
 */
package org.nasdanika.sdk.runtime.models.core.accounting.impl;

import java.lang.reflect.InvocationTargetException;

import java.time.LocalDate;

import java.util.Collection;
import java.util.LinkedHashSet;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EcoreEList.UnmodifiableEList;

import org.eclipse.emf.ecore.util.InternalEList;

import org.nasdanika.sdk.runtime.models.core.accounting.Account;
import org.nasdanika.sdk.runtime.models.core.accounting.AccountingPackage;
import org.nasdanika.sdk.runtime.models.core.accounting.Commodity;
import org.nasdanika.sdk.runtime.models.core.accounting.Dated;
import org.nasdanika.sdk.runtime.models.core.accounting.Entry;
import org.nasdanika.sdk.runtime.models.core.accounting.EntryContainer;
import org.nasdanika.sdk.runtime.models.core.accounting.Source;

import org.nasdanika.sdk.runtime.models.core.base.impl.NamedElementImpl;

import org.nasdanika.sdk.runtime.models.core.iam.AccessControlEntry;
import org.nasdanika.sdk.runtime.models.core.iam.AccessControlled;
import org.nasdanika.sdk.runtime.models.core.iam.IamPackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Lifecycle;
import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage;

import org.nasdanika.sdk.runtime.models.core.lifecycle.LifecyclePackage.Literals;

import org.nasdanika.sdk.runtime.models.core.lifecycle.Sojourn;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Stage;
import org.nasdanika.sdk.runtime.models.core.lifecycle.Staged;

import org.nasdanika.sdk.runtime.models.core.occupancy.Occupancy;
import org.nasdanika.sdk.runtime.models.core.occupancy.OccupancyPackage;
import org.nasdanika.sdk.runtime.models.core.occupancy.Situated;

import org.nasdanika.sdk.runtime.models.core.role.AbstractActor;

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
 * An implementation of the model object '<em><b>Entry</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getOccupancies <em>Occupancies</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getDate <em>Date</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getAccessControl <em>Access Control</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getEncryptedFeatures <em>Encrypted Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getVariantFeatures <em>Variant Features</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getSignatures <em>Signatures</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getLifecycles <em>Lifecycles</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getSojourns <em>Sojourns</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getCurrent <em>Current</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getWork <em>Work</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getContainer <em>Container</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getSource <em>Source</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getCommodity <em>Commodity</em>}</li>
 *   <li>{@link org.nasdanika.sdk.runtime.models.core.accounting.impl.EntryImpl#getCounterparty <em>Counterparty</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class EntryImpl extends NamedElementImpl implements Entry {
	/**
	 * The default value of the '{@link #getDate() <em>Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDate()
	 * @generated
	 * @ordered
	 */
	protected static final LocalDate DATE_EDEFAULT = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EntryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return AccountingPackage.Literals.ENTRY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Occupancy> getOccupancies() {
		return (EList<Occupancy>)eDynamicGet(AccountingPackage.ENTRY__OCCUPANCIES, OccupancyPackage.Literals.SITUATED__OCCUPANCIES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate getDate() {
		return (LocalDate)eDynamicGet(AccountingPackage.ENTRY__DATE, AccountingPackage.Literals.DATED__DATE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setDate(LocalDate newDate) {
		eDynamicSet(AccountingPackage.ENTRY__DATE, AccountingPackage.Literals.DATED__DATE, newDate);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<AccessControlEntry> getAccessControl() {
		return (EList<AccessControlEntry>)eDynamicGet(AccountingPackage.ENTRY__ACCESS_CONTROL, IamPackage.Literals.ACCESS_CONTROLLED__ACCESS_CONTROL, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<EncryptedFeature> getEncryptedFeatures() {
		return (EList<EncryptedFeature>)eDynamicGet(AccountingPackage.ENTRY__ENCRYPTED_FEATURES, SealPackage.Literals.SEALED_ELEMENT__ENCRYPTED_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<VariantFeature> getVariantFeatures() {
		return (EList<VariantFeature>)eDynamicGet(AccountingPackage.ENTRY__VARIANT_FEATURES, SealPackage.Literals.SEALED_ELEMENT__VARIANT_FEATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Signature> getSignatures() {
		return (EList<Signature>)eDynamicGet(AccountingPackage.ENTRY__SIGNATURES, SealPackage.Literals.SEALED_ELEMENT__SIGNATURES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Lifecycle> getLifecycles() {
		return (EList<Lifecycle>)eDynamicGet(AccountingPackage.ENTRY__LIFECYCLES, LifecyclePackage.Literals.STAGED__LIFECYCLES, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	public EList<Sojourn> getSojourns() {
		return (EList<Sojourn>)eDynamicGet(AccountingPackage.ENTRY__SOJOURNS, LifecyclePackage.Literals.STAGED__SOJOURNS, true, true);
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
	public EList<AbstractWork> getWork() {
		return (EList<AbstractWork>)eDynamicGet(AccountingPackage.ENTRY__WORK, WorkPackage.Literals.WORKABLE__WORK, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EntryContainer getContainer() {
		return (EntryContainer)eDynamicGet(AccountingPackage.ENTRY__CONTAINER, AccountingPackage.Literals.ENTRY__CONTAINER, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EntryContainer basicGetContainer() {
		return (EntryContainer)eDynamicGet(AccountingPackage.ENTRY__CONTAINER, AccountingPackage.Literals.ENTRY__CONTAINER, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetContainer(EntryContainer newContainer, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newContainer, AccountingPackage.ENTRY__CONTAINER, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setContainer(EntryContainer newContainer) {
		eDynamicSet(AccountingPackage.ENTRY__CONTAINER, AccountingPackage.Literals.ENTRY__CONTAINER, newContainer);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Source getSource() {
		return (Source)eDynamicGet(AccountingPackage.ENTRY__SOURCE, AccountingPackage.Literals.ENTRY__SOURCE, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Source basicGetSource() {
		return (Source)eDynamicGet(AccountingPackage.ENTRY__SOURCE, AccountingPackage.Literals.ENTRY__SOURCE, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setSource(Source newSource) {
		eDynamicSet(AccountingPackage.ENTRY__SOURCE, AccountingPackage.Literals.ENTRY__SOURCE, newSource);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getCommodity() {
		return (Commodity)eDynamicGet(AccountingPackage.ENTRY__COMMODITY, AccountingPackage.Literals.ENTRY__COMMODITY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity basicGetCommodity() {
		return (Commodity)eDynamicGet(AccountingPackage.ENTRY__COMMODITY, AccountingPackage.Literals.ENTRY__COMMODITY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCommodity(Commodity newCommodity) {
		eDynamicSet(AccountingPackage.ENTRY__COMMODITY, AccountingPackage.Literals.ENTRY__COMMODITY, newCommodity);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActor getCounterparty() {
		return (AbstractActor)eDynamicGet(AccountingPackage.ENTRY__COUNTERPARTY, AccountingPackage.Literals.ENTRY__COUNTERPARTY, true, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public AbstractActor basicGetCounterparty() {
		return (AbstractActor)eDynamicGet(AccountingPackage.ENTRY__COUNTERPARTY, AccountingPackage.Literals.ENTRY__COUNTERPARTY, false, true);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void setCounterparty(AbstractActor newCounterparty) {
		eDynamicSet(AccountingPackage.ENTRY__COUNTERPARTY, AccountingPackage.Literals.ENTRY__COUNTERPARTY, newCounterparty);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Account getAccount() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getAccount(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Stage getStage() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getStage(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Commodity getEffectiveCommodity() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveCommodity(this);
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
	public LocalDate getEffectiveDate() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveDate(this);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Occupancy getEffectiveOccupancy() {
		return org.nasdanika.sdk.runtime.models.core.util.AccountingSupport.getEffectiveOccupancy(this);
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
			case AccountingPackage.ENTRY__OCCUPANCIES:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getOccupancies()).basicAdd(otherEnd, msgs);
			case AccountingPackage.ENTRY__WORK:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getWork()).basicAdd(otherEnd, msgs);
			case AccountingPackage.ENTRY__CONTAINER:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetContainer((EntryContainer)otherEnd, msgs);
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
			case AccountingPackage.ENTRY__OCCUPANCIES:
				return ((InternalEList<?>)getOccupancies()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ENTRY__ACCESS_CONTROL:
				return ((InternalEList<?>)getAccessControl()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ENTRY__ENCRYPTED_FEATURES:
				return ((InternalEList<?>)getEncryptedFeatures()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ENTRY__VARIANT_FEATURES:
				return ((InternalEList<?>)getVariantFeatures()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ENTRY__SIGNATURES:
				return ((InternalEList<?>)getSignatures()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ENTRY__SOJOURNS:
				return ((InternalEList<?>)getSojourns()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ENTRY__WORK:
				return ((InternalEList<?>)getWork()).basicRemove(otherEnd, msgs);
			case AccountingPackage.ENTRY__CONTAINER:
				return basicSetContainer(null, msgs);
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
			case AccountingPackage.ENTRY__CONTAINER:
				return eInternalContainer().eInverseRemove(this, AccountingPackage.ENTRY_CONTAINER__ENTRIES, EntryContainer.class, msgs);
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
			case AccountingPackage.ENTRY__OCCUPANCIES:
				return getOccupancies();
			case AccountingPackage.ENTRY__DATE:
				return getDate();
			case AccountingPackage.ENTRY__ACCESS_CONTROL:
				return getAccessControl();
			case AccountingPackage.ENTRY__ENCRYPTED_FEATURES:
				return getEncryptedFeatures();
			case AccountingPackage.ENTRY__VARIANT_FEATURES:
				return getVariantFeatures();
			case AccountingPackage.ENTRY__SIGNATURES:
				return getSignatures();
			case AccountingPackage.ENTRY__LIFECYCLES:
				return getLifecycles();
			case AccountingPackage.ENTRY__SOJOURNS:
				return getSojourns();
			case AccountingPackage.ENTRY__CURRENT:
				return getCurrent();
			case AccountingPackage.ENTRY__WORK:
				return getWork();
			case AccountingPackage.ENTRY__CONTAINER:
				if (resolve) return getContainer();
				return basicGetContainer();
			case AccountingPackage.ENTRY__SOURCE:
				if (resolve) return getSource();
				return basicGetSource();
			case AccountingPackage.ENTRY__COMMODITY:
				if (resolve) return getCommodity();
				return basicGetCommodity();
			case AccountingPackage.ENTRY__COUNTERPARTY:
				if (resolve) return getCounterparty();
				return basicGetCounterparty();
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
			case AccountingPackage.ENTRY__OCCUPANCIES:
				getOccupancies().clear();
				getOccupancies().addAll((Collection<? extends Occupancy>)newValue);
				return;
			case AccountingPackage.ENTRY__DATE:
				setDate((LocalDate)newValue);
				return;
			case AccountingPackage.ENTRY__ACCESS_CONTROL:
				getAccessControl().clear();
				getAccessControl().addAll((Collection<? extends AccessControlEntry>)newValue);
				return;
			case AccountingPackage.ENTRY__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				getEncryptedFeatures().addAll((Collection<? extends EncryptedFeature>)newValue);
				return;
			case AccountingPackage.ENTRY__VARIANT_FEATURES:
				getVariantFeatures().clear();
				getVariantFeatures().addAll((Collection<? extends VariantFeature>)newValue);
				return;
			case AccountingPackage.ENTRY__SIGNATURES:
				getSignatures().clear();
				getSignatures().addAll((Collection<? extends Signature>)newValue);
				return;
			case AccountingPackage.ENTRY__LIFECYCLES:
				getLifecycles().clear();
				getLifecycles().addAll((Collection<? extends Lifecycle>)newValue);
				return;
			case AccountingPackage.ENTRY__SOJOURNS:
				getSojourns().clear();
				getSojourns().addAll((Collection<? extends Sojourn>)newValue);
				return;
			case AccountingPackage.ENTRY__WORK:
				getWork().clear();
				getWork().addAll((Collection<? extends AbstractWork>)newValue);
				return;
			case AccountingPackage.ENTRY__CONTAINER:
				setContainer((EntryContainer)newValue);
				return;
			case AccountingPackage.ENTRY__SOURCE:
				setSource((Source)newValue);
				return;
			case AccountingPackage.ENTRY__COMMODITY:
				setCommodity((Commodity)newValue);
				return;
			case AccountingPackage.ENTRY__COUNTERPARTY:
				setCounterparty((AbstractActor)newValue);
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
			case AccountingPackage.ENTRY__OCCUPANCIES:
				getOccupancies().clear();
				return;
			case AccountingPackage.ENTRY__DATE:
				setDate(DATE_EDEFAULT);
				return;
			case AccountingPackage.ENTRY__ACCESS_CONTROL:
				getAccessControl().clear();
				return;
			case AccountingPackage.ENTRY__ENCRYPTED_FEATURES:
				getEncryptedFeatures().clear();
				return;
			case AccountingPackage.ENTRY__VARIANT_FEATURES:
				getVariantFeatures().clear();
				return;
			case AccountingPackage.ENTRY__SIGNATURES:
				getSignatures().clear();
				return;
			case AccountingPackage.ENTRY__LIFECYCLES:
				getLifecycles().clear();
				return;
			case AccountingPackage.ENTRY__SOJOURNS:
				getSojourns().clear();
				return;
			case AccountingPackage.ENTRY__WORK:
				getWork().clear();
				return;
			case AccountingPackage.ENTRY__CONTAINER:
				setContainer((EntryContainer)null);
				return;
			case AccountingPackage.ENTRY__SOURCE:
				setSource((Source)null);
				return;
			case AccountingPackage.ENTRY__COMMODITY:
				setCommodity((Commodity)null);
				return;
			case AccountingPackage.ENTRY__COUNTERPARTY:
				setCounterparty((AbstractActor)null);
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
			case AccountingPackage.ENTRY__OCCUPANCIES:
				return !getOccupancies().isEmpty();
			case AccountingPackage.ENTRY__DATE:
				return DATE_EDEFAULT == null ? getDate() != null : !DATE_EDEFAULT.equals(getDate());
			case AccountingPackage.ENTRY__ACCESS_CONTROL:
				return !getAccessControl().isEmpty();
			case AccountingPackage.ENTRY__ENCRYPTED_FEATURES:
				return !getEncryptedFeatures().isEmpty();
			case AccountingPackage.ENTRY__VARIANT_FEATURES:
				return !getVariantFeatures().isEmpty();
			case AccountingPackage.ENTRY__SIGNATURES:
				return !getSignatures().isEmpty();
			case AccountingPackage.ENTRY__LIFECYCLES:
				return !getLifecycles().isEmpty();
			case AccountingPackage.ENTRY__SOJOURNS:
				return !getSojourns().isEmpty();
			case AccountingPackage.ENTRY__CURRENT:
				return !getCurrent().isEmpty();
			case AccountingPackage.ENTRY__WORK:
				return !getWork().isEmpty();
			case AccountingPackage.ENTRY__CONTAINER:
				return basicGetContainer() != null;
			case AccountingPackage.ENTRY__SOURCE:
				return basicGetSource() != null;
			case AccountingPackage.ENTRY__COMMODITY:
				return basicGetCommodity() != null;
			case AccountingPackage.ENTRY__COUNTERPARTY:
				return basicGetCounterparty() != null;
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
		if (baseClass == Situated.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ENTRY__OCCUPANCIES: return OccupancyPackage.SITUATED__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Dated.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ENTRY__DATE: return AccountingPackage.DATED__DATE;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ENTRY__ACCESS_CONTROL: return IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ENTRY__ENCRYPTED_FEATURES: return SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES;
				case AccountingPackage.ENTRY__VARIANT_FEATURES: return SealPackage.SEALED_ELEMENT__VARIANT_FEATURES;
				case AccountingPackage.ENTRY__SIGNATURES: return SealPackage.SEALED_ELEMENT__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ENTRY__LIFECYCLES: return LifecyclePackage.STAGED__LIFECYCLES;
				case AccountingPackage.ENTRY__SOJOURNS: return LifecyclePackage.STAGED__SOJOURNS;
				case AccountingPackage.ENTRY__CURRENT: return LifecyclePackage.STAGED__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (derivedFeatureID) {
				case AccountingPackage.ENTRY__WORK: return WorkPackage.WORKABLE__WORK;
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
		if (baseClass == Situated.class) {
			switch (baseFeatureID) {
				case OccupancyPackage.SITUATED__OCCUPANCIES: return AccountingPackage.ENTRY__OCCUPANCIES;
				default: return -1;
			}
		}
		if (baseClass == Dated.class) {
			switch (baseFeatureID) {
				case AccountingPackage.DATED__DATE: return AccountingPackage.ENTRY__DATE;
				default: return -1;
			}
		}
		if (baseClass == AccessControlled.class) {
			switch (baseFeatureID) {
				case IamPackage.ACCESS_CONTROLLED__ACCESS_CONTROL: return AccountingPackage.ENTRY__ACCESS_CONTROL;
				default: return -1;
			}
		}
		if (baseClass == SealedElement.class) {
			switch (baseFeatureID) {
				case SealPackage.SEALED_ELEMENT__ENCRYPTED_FEATURES: return AccountingPackage.ENTRY__ENCRYPTED_FEATURES;
				case SealPackage.SEALED_ELEMENT__VARIANT_FEATURES: return AccountingPackage.ENTRY__VARIANT_FEATURES;
				case SealPackage.SEALED_ELEMENT__SIGNATURES: return AccountingPackage.ENTRY__SIGNATURES;
				default: return -1;
			}
		}
		if (baseClass == Staged.class) {
			switch (baseFeatureID) {
				case LifecyclePackage.STAGED__LIFECYCLES: return AccountingPackage.ENTRY__LIFECYCLES;
				case LifecyclePackage.STAGED__SOJOURNS: return AccountingPackage.ENTRY__SOJOURNS;
				case LifecyclePackage.STAGED__CURRENT: return AccountingPackage.ENTRY__CURRENT;
				default: return -1;
			}
		}
		if (baseClass == Workable.class) {
			switch (baseFeatureID) {
				case WorkPackage.WORKABLE__WORK: return AccountingPackage.ENTRY__WORK;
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
		if (baseClass == Situated.class) {
			switch (baseOperationID) {
				default: return -1;
			}
		}
		if (baseClass == Dated.class) {
			switch (baseOperationID) {
				case AccountingPackage.DATED___GET_EFFECTIVE_DATE: return AccountingPackage.ENTRY___GET_EFFECTIVE_DATE;
				case AccountingPackage.DATED___GET_EFFECTIVE_OCCUPANCY: return AccountingPackage.ENTRY___GET_EFFECTIVE_OCCUPANCY;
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
		if (baseClass == Workable.class) {
			switch (baseOperationID) {
				case WorkPackage.WORKABLE___GET_ALL_WORK: return AccountingPackage.ENTRY___GET_ALL_WORK;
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
			case AccountingPackage.ENTRY___GET_ACCOUNT:
				return getAccount();
			case AccountingPackage.ENTRY___GET_STAGE:
				return getStage();
			case AccountingPackage.ENTRY___GET_EFFECTIVE_COMMODITY:
				return getEffectiveCommodity();
			case AccountingPackage.ENTRY___GET_ALL_WORK:
				return getAllWork();
			case AccountingPackage.ENTRY___GET_EFFECTIVE_DATE:
				return getEffectiveDate();
			case AccountingPackage.ENTRY___GET_EFFECTIVE_OCCUPANCY:
				return getEffectiveOccupancy();
		}
		return super.eInvoke(operationID, arguments);
	}

} //EntryImpl
