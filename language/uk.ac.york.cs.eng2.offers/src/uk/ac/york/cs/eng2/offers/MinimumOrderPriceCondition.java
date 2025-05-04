/**
 */
package uk.ac.york.cs.eng2.offers;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Minimum Order Price Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.MinimumOrderPriceCondition#getMinimumPrice <em>Minimum Price</em>}</li>
 * </ul>
 *
 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getMinimumOrderPriceCondition()
 * @model
 * @generated
 */
public interface MinimumOrderPriceCondition extends Condition {
	/**
	 * Returns the value of the '<em><b>Minimum Price</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Minimum Price</em>' attribute.
	 * @see #setMinimumPrice(double)
	 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getMinimumOrderPriceCondition_MinimumPrice()
	 * @model
	 * @generated
	 */
	double getMinimumPrice();

	/**
	 * Sets the value of the '{@link uk.ac.york.cs.eng2.offers.MinimumOrderPriceCondition#getMinimumPrice <em>Minimum Price</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Minimum Price</em>' attribute.
	 * @see #getMinimumPrice()
	 * @generated
	 */
	void setMinimumPrice(double value);

} // MinimumOrderPriceCondition
