/**
 */
package uk.ac.york.cs.eng2.offers.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import uk.ac.york.cs.eng2.offers.MinimumOrderPriceCondition;
import uk.ac.york.cs.eng2.offers.OffersPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Minimum Order Price Condition</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.impl.MinimumOrderPriceConditionImpl#getMinimumPrice <em>Minimum Price</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MinimumOrderPriceConditionImpl extends ConditionImpl implements MinimumOrderPriceCondition {
	/**
	 * The default value of the '{@link #getMinimumPrice() <em>Minimum Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinimumPrice()
	 * @generated
	 * @ordered
	 */
	protected static final double MINIMUM_PRICE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMinimumPrice() <em>Minimum Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinimumPrice()
	 * @generated
	 * @ordered
	 */
	protected double minimumPrice = MINIMUM_PRICE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MinimumOrderPriceConditionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OffersPackage.Literals.MINIMUM_ORDER_PRICE_CONDITION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMinimumPrice() {
		return minimumPrice;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMinimumPrice(double newMinimumPrice) {
		double oldMinimumPrice = minimumPrice;
		minimumPrice = newMinimumPrice;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, OffersPackage.MINIMUM_ORDER_PRICE_CONDITION__MINIMUM_PRICE, oldMinimumPrice, minimumPrice));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case OffersPackage.MINIMUM_ORDER_PRICE_CONDITION__MINIMUM_PRICE:
				return getMinimumPrice();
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
			case OffersPackage.MINIMUM_ORDER_PRICE_CONDITION__MINIMUM_PRICE:
				setMinimumPrice((Double)newValue);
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
			case OffersPackage.MINIMUM_ORDER_PRICE_CONDITION__MINIMUM_PRICE:
				setMinimumPrice(MINIMUM_PRICE_EDEFAULT);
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
			case OffersPackage.MINIMUM_ORDER_PRICE_CONDITION__MINIMUM_PRICE:
				return minimumPrice != MINIMUM_PRICE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (minimumPrice: ");
		result.append(minimumPrice);
		result.append(')');
		return result.toString();
	}

} //MinimumOrderPriceConditionImpl
