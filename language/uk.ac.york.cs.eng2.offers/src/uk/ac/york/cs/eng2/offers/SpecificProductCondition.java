/**
 */
package uk.ac.york.cs.eng2.offers;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Specific Product Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link uk.ac.york.cs.eng2.offers.SpecificProductCondition#getRequiredProduct <em>Required Product</em>}</li>
 *   <li>{@link uk.ac.york.cs.eng2.offers.SpecificProductCondition#getAmount <em>Amount</em>}</li>
 * </ul>
 *
 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getSpecificProductCondition()
 * @model
 * @generated
 */
public interface SpecificProductCondition extends Condition {
	/**
	 * Returns the value of the '<em><b>Required Product</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Required Product</em>' reference.
	 * @see #setRequiredProduct(Product)
	 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getSpecificProductCondition_RequiredProduct()
	 * @model
	 * @generated
	 */
	Product getRequiredProduct();

	/**
	 * Sets the value of the '{@link uk.ac.york.cs.eng2.offers.SpecificProductCondition#getRequiredProduct <em>Required Product</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Required Product</em>' reference.
	 * @see #getRequiredProduct()
	 * @generated
	 */
	void setRequiredProduct(Product value);

	/**
	 * Returns the value of the '<em><b>Amount</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Amount</em>' attribute.
	 * @see #setAmount(int)
	 * @see uk.ac.york.cs.eng2.offers.OffersPackage#getSpecificProductCondition_Amount()
	 * @model
	 * @generated
	 */
	int getAmount();

	/**
	 * Sets the value of the '{@link uk.ac.york.cs.eng2.offers.SpecificProductCondition#getAmount <em>Amount</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Amount</em>' attribute.
	 * @see #getAmount()
	 * @generated
	 */
	void setAmount(int value);

} // SpecificProductCondition
