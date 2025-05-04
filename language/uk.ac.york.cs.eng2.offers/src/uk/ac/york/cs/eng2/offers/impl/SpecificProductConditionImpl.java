/**
 */
package uk.ac.york.cs.eng2.offers.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import uk.ac.york.cs.eng2.offers.OffersPackage;
import uk.ac.york.cs.eng2.offers.Product;
import uk.ac.york.cs.eng2.offers.SpecificProductCondition;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Specific Product Condition</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.impl.SpecificProductConditionImpl#getRequiredProduct <em>Required Product</em>}</li>
 *   <li>{@link uk.ac.york.cs.eng2.offers.impl.SpecificProductConditionImpl#getAmount <em>Amount</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SpecificProductConditionImpl extends ConditionImpl implements SpecificProductCondition {
	/**
	 * The cached value of the '{@link #getRequiredProduct() <em>Required Product</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRequiredProduct()
	 * @generated
	 * @ordered
	 */
	protected Product requiredProduct;

	/**
	 * The default value of the '{@link #getAmount() <em>Amount</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAmount()
	 * @generated
	 * @ordered
	 */
	protected static final int AMOUNT_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getAmount() <em>Amount</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAmount()
	 * @generated
	 * @ordered
	 */
	protected int amount = AMOUNT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SpecificProductConditionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OffersPackage.Literals.SPECIFIC_PRODUCT_CONDITION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Product getRequiredProduct() {
		if (requiredProduct != null && requiredProduct.eIsProxy()) {
			InternalEObject oldRequiredProduct = (InternalEObject)requiredProduct;
			requiredProduct = (Product)eResolveProxy(oldRequiredProduct);
			if (requiredProduct != oldRequiredProduct) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, OffersPackage.SPECIFIC_PRODUCT_CONDITION__REQUIRED_PRODUCT, oldRequiredProduct, requiredProduct));
			}
		}
		return requiredProduct;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Product basicGetRequiredProduct() {
		return requiredProduct;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRequiredProduct(Product newRequiredProduct) {
		Product oldRequiredProduct = requiredProduct;
		requiredProduct = newRequiredProduct;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, OffersPackage.SPECIFIC_PRODUCT_CONDITION__REQUIRED_PRODUCT, oldRequiredProduct, requiredProduct));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getAmount() {
		return amount;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAmount(int newAmount) {
		int oldAmount = amount;
		amount = newAmount;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, OffersPackage.SPECIFIC_PRODUCT_CONDITION__AMOUNT, oldAmount, amount));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case OffersPackage.SPECIFIC_PRODUCT_CONDITION__REQUIRED_PRODUCT:
				if (resolve) return getRequiredProduct();
				return basicGetRequiredProduct();
			case OffersPackage.SPECIFIC_PRODUCT_CONDITION__AMOUNT:
				return getAmount();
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
			case OffersPackage.SPECIFIC_PRODUCT_CONDITION__REQUIRED_PRODUCT:
				setRequiredProduct((Product)newValue);
				return;
			case OffersPackage.SPECIFIC_PRODUCT_CONDITION__AMOUNT:
				setAmount((Integer)newValue);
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
			case OffersPackage.SPECIFIC_PRODUCT_CONDITION__REQUIRED_PRODUCT:
				setRequiredProduct((Product)null);
				return;
			case OffersPackage.SPECIFIC_PRODUCT_CONDITION__AMOUNT:
				setAmount(AMOUNT_EDEFAULT);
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
			case OffersPackage.SPECIFIC_PRODUCT_CONDITION__REQUIRED_PRODUCT:
				return requiredProduct != null;
			case OffersPackage.SPECIFIC_PRODUCT_CONDITION__AMOUNT:
				return amount != AMOUNT_EDEFAULT;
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
		result.append(" (amount: ");
		result.append(amount);
		result.append(')');
		return result.toString();
	}

} //SpecificProductConditionImpl
