/**
 */
package offers;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Maximum Order Count Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link offers.MaximumOrderCountCondition#getMaxOrders <em>Max Orders</em>}</li>
 * </ul>
 *
 * @see offers.OffersPackage#getMaximumOrderCountCondition()
 * @model
 * @generated
 */
public interface MaximumOrderCountCondition extends Condition {
	/**
	 * Returns the value of the '<em><b>Max Orders</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Orders</em>' attribute.
	 * @see #setMaxOrders(int)
	 * @see offers.OffersPackage#getMaximumOrderCountCondition_MaxOrders()
	 * @model
	 * @generated
	 */
	int getMaxOrders();

	/**
	 * Sets the value of the '{@link offers.MaximumOrderCountCondition#getMaxOrders <em>Max Orders</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Orders</em>' attribute.
	 * @see #getMaxOrders()
	 * @generated
	 */
	void setMaxOrders(int value);

} // MaximumOrderCountCondition
