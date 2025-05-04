/**
 */
package uk.ac.york.cs.eng2.offers;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Free Product Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.FreeProductAction#getFreeProduct <em>Free Product</em>}</li>
 * </ul>
 *
 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getFreeProductAction()
 * @model
 * @generated
 */
public interface FreeProductAction extends Action {
	/**
	 * Returns the value of the '<em><b>Free Product</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Free Product</em>' reference.
	 * @see #setFreeProduct(Product)
	 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getFreeProductAction_FreeProduct()
	 * @model
	 * @generated
	 */
	Product getFreeProduct();

	/**
	 * Sets the value of the '{@link uk.ac.york.cs.eng2.offers.FreeProductAction#getFreeProduct <em>Free Product</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Free Product</em>' reference.
	 * @see #getFreeProduct()
	 * @generated
	 */
	void setFreeProduct(Product value);

} // FreeProductAction
