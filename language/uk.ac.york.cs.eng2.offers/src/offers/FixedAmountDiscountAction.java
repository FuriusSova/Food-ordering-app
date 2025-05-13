/**
 */
package offers;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Fixed Amount Discount Action</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link offers.FixedAmountDiscountAction#getDiscountAmount <em>Discount Amount</em>}</li>
 * </ul>
 *
 * @see offers.OffersPackage#getFixedAmountDiscountAction()
 * @model
 * @generated
 */
public interface FixedAmountDiscountAction extends Action {
	/**
	 * Returns the value of the '<em><b>Discount Amount</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Discount Amount</em>' attribute.
	 * @see #setDiscountAmount(double)
	 * @see offers.OffersPackage#getFixedAmountDiscountAction_DiscountAmount()
	 * @model
	 * @generated
	 */
	double getDiscountAmount();

	/**
	 * Sets the value of the '{@link offers.FixedAmountDiscountAction#getDiscountAmount <em>Discount Amount</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Discount Amount</em>' attribute.
	 * @see #getDiscountAmount()
	 * @generated
	 */
	void setDiscountAmount(double value);

} // FixedAmountDiscountAction
