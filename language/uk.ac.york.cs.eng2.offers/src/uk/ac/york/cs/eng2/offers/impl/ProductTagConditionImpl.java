/**
 */
package uk.ac.york.cs.eng2.offers.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import uk.ac.york.cs.eng2.offers.OffersPackage;
import uk.ac.york.cs.eng2.offers.ProductTagCondition;
import uk.ac.york.cs.eng2.offers.Tag;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Product Tag Condition</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.impl.ProductTagConditionImpl#getRequiredTag <em>Required Tag</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ProductTagConditionImpl extends ConditionImpl implements ProductTagCondition {
	/**
	 * The cached value of the '{@link #getRequiredTag() <em>Required Tag</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRequiredTag()
	 * @generated
	 * @ordered
	 */
	protected Tag requiredTag;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ProductTagConditionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OffersPackage.Literals.PRODUCT_TAG_CONDITION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Tag getRequiredTag() {
		if (requiredTag != null && requiredTag.eIsProxy()) {
			InternalEObject oldRequiredTag = (InternalEObject)requiredTag;
			requiredTag = (Tag)eResolveProxy(oldRequiredTag);
			if (requiredTag != oldRequiredTag) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, OffersPackage.PRODUCT_TAG_CONDITION__REQUIRED_TAG, oldRequiredTag, requiredTag));
			}
		}
		return requiredTag;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Tag basicGetRequiredTag() {
		return requiredTag;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRequiredTag(Tag newRequiredTag) {
		Tag oldRequiredTag = requiredTag;
		requiredTag = newRequiredTag;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, OffersPackage.PRODUCT_TAG_CONDITION__REQUIRED_TAG, oldRequiredTag, requiredTag));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case OffersPackage.PRODUCT_TAG_CONDITION__REQUIRED_TAG:
				if (resolve) return getRequiredTag();
				return basicGetRequiredTag();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case OffersPackage.PRODUCT_TAG_CONDITION__REQUIRED_TAG:
				setRequiredTag((Tag)newValue);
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
			case OffersPackage.PRODUCT_TAG_CONDITION__REQUIRED_TAG:
				setRequiredTag((Tag)null);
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
			case OffersPackage.PRODUCT_TAG_CONDITION__REQUIRED_TAG:
				return requiredTag != null;
		}
		return super.eIsSet(featureID);
	}

} //ProductTagConditionImpl
