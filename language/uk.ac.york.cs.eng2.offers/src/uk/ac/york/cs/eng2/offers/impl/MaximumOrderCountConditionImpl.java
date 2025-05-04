/**
 */
package uk.ac.york.cs.eng2.offers.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import uk.ac.york.cs.eng2.offers.MaximumOrderCountCondition;
import uk.ac.york.cs.eng2.offers.OffersPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Maximum Order Count Condition</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.impl.MaximumOrderCountConditionImpl#getMaxOrders <em>Max Orders</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MaximumOrderCountConditionImpl extends ConditionImpl implements MaximumOrderCountCondition {
	/**
	 * The default value of the '{@link #getMaxOrders() <em>Max Orders</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxOrders()
	 * @generated
	 * @ordered
	 */
	protected static final int MAX_ORDERS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMaxOrders() <em>Max Orders</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxOrders()
	 * @generated
	 * @ordered
	 */
	protected int maxOrders = MAX_ORDERS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MaximumOrderCountConditionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OffersPackage.Literals.MAXIMUM_ORDER_COUNT_CONDITION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMaxOrders() {
		return maxOrders;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxOrders(int newMaxOrders) {
		int oldMaxOrders = maxOrders;
		maxOrders = newMaxOrders;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, OffersPackage.MAXIMUM_ORDER_COUNT_CONDITION__MAX_ORDERS, oldMaxOrders, maxOrders));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case OffersPackage.MAXIMUM_ORDER_COUNT_CONDITION__MAX_ORDERS:
				return getMaxOrders();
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
			case OffersPackage.MAXIMUM_ORDER_COUNT_CONDITION__MAX_ORDERS:
				setMaxOrders((Integer)newValue);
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
			case OffersPackage.MAXIMUM_ORDER_COUNT_CONDITION__MAX_ORDERS:
				setMaxOrders(MAX_ORDERS_EDEFAULT);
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
			case OffersPackage.MAXIMUM_ORDER_COUNT_CONDITION__MAX_ORDERS:
				return maxOrders != MAX_ORDERS_EDEFAULT;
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
		result.append(" (maxOrders: ");
		result.append(maxOrders);
		result.append(')');
		return result.toString();
	}

} //MaximumOrderCountConditionImpl
