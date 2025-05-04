/**
 */
package uk.ac.york.cs.eng2.offers.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import uk.ac.york.cs.eng2.offers.FixedPriceBundleAction;
import uk.ac.york.cs.eng2.offers.OffersPackage;
import uk.ac.york.cs.eng2.offers.Product;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fixed Price Bundle Action</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.impl.FixedPriceBundleActionImpl#getBundledProduct <em>Bundled Product</em>}</li>
 *   <li>{@link uk.ac.york.cs.eng2.offers.impl.FixedPriceBundleActionImpl#getBundlePrice <em>Bundle Price</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FixedPriceBundleActionImpl extends ActionImpl implements FixedPriceBundleAction {
	/**
	 * The cached value of the '{@link #getBundledProduct() <em>Bundled Product</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBundledProduct()
	 * @generated
	 * @ordered
	 */
	protected Product bundledProduct;

	/**
	 * The default value of the '{@link #getBundlePrice() <em>Bundle Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBundlePrice()
	 * @generated
	 * @ordered
	 */
	protected static final double BUNDLE_PRICE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getBundlePrice() <em>Bundle Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBundlePrice()
	 * @generated
	 * @ordered
	 */
	protected double bundlePrice = BUNDLE_PRICE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected FixedPriceBundleActionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return OffersPackage.Literals.FIXED_PRICE_BUNDLE_ACTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Product getBundledProduct() {
		if (bundledProduct != null && bundledProduct.eIsProxy()) {
			InternalEObject oldBundledProduct = (InternalEObject)bundledProduct;
			bundledProduct = (Product)eResolveProxy(oldBundledProduct);
			if (bundledProduct != oldBundledProduct) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLED_PRODUCT, oldBundledProduct, bundledProduct));
			}
		}
		return bundledProduct;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Product basicGetBundledProduct() {
		return bundledProduct;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBundledProduct(Product newBundledProduct) {
		Product oldBundledProduct = bundledProduct;
		bundledProduct = newBundledProduct;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLED_PRODUCT, oldBundledProduct, bundledProduct));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getBundlePrice() {
		return bundlePrice;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBundlePrice(double newBundlePrice) {
		double oldBundlePrice = bundlePrice;
		bundlePrice = newBundlePrice;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLE_PRICE, oldBundlePrice, bundlePrice));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLED_PRODUCT:
				if (resolve) return getBundledProduct();
				return basicGetBundledProduct();
			case OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLE_PRICE:
				return getBundlePrice();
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
			case OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLED_PRODUCT:
				setBundledProduct((Product)newValue);
				return;
			case OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLE_PRICE:
				setBundlePrice((Double)newValue);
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
			case OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLED_PRODUCT:
				setBundledProduct((Product)null);
				return;
			case OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLE_PRICE:
				setBundlePrice(BUNDLE_PRICE_EDEFAULT);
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
			case OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLED_PRODUCT:
				return bundledProduct != null;
			case OffersPackage.FIXED_PRICE_BUNDLE_ACTION__BUNDLE_PRICE:
				return bundlePrice != BUNDLE_PRICE_EDEFAULT;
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
		result.append(" (bundlePrice: ");
		result.append(bundlePrice);
		result.append(')');
		return result.toString();
	}

} //FixedPriceBundleActionImpl
