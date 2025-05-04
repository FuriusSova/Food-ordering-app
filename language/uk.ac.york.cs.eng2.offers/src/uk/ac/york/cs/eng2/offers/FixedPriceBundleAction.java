/**
 */
package uk.ac.york.cs.eng2.offers;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Fixed Price Bundle Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.FixedPriceBundleAction#getBundledProduct <em>Bundled Product</em>}</li>
 *   <li>{@link uk.ac.york.cs.eng2.offers.FixedPriceBundleAction#getBundlePrice <em>Bundle Price</em>}</li>
 * </ul>
 *
 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getFixedPriceBundleAction()
 * @model
 * @generated
 */
public interface FixedPriceBundleAction extends Action {
	/**
	 * Returns the value of the '<em><b>Bundled Product</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bundled Product</em>' reference.
	 * @see #setBundledProduct(Product)
	 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getFixedPriceBundleAction_BundledProduct()
	 * @model
	 * @generated
	 */
	Product getBundledProduct();

	/**
	 * Sets the value of the '{@link uk.ac.york.cs.eng2.offers.FixedPriceBundleAction#getBundledProduct <em>Bundled Product</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bundled Product</em>' reference.
	 * @see #getBundledProduct()
	 * @generated
	 */
	void setBundledProduct(Product value);

	/**
	 * Returns the value of the '<em><b>Bundle Price</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bundle Price</em>' attribute.
	 * @see #setBundlePrice(double)
	 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getFixedPriceBundleAction_BundlePrice()
	 * @model
	 * @generated
	 */
	double getBundlePrice();

	/**
	 * Sets the value of the '{@link uk.ac.york.cs.eng2.offers.FixedPriceBundleAction#getBundlePrice <em>Bundle Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bundle Price</em>' attribute.
	 * @see #getBundlePrice()
	 * @generated
	 */
	void setBundlePrice(double value);

} // FixedPriceBundleAction
