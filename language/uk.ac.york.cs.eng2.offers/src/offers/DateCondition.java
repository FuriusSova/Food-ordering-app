/**
 */
package offers;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Date Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link offers.DateCondition#getDay <em>Day</em>}</li>
 * </ul>
 *
 * @see offers.OffersPackage#getDateCondition()
 * @model
 * @generated
 */
public interface DateCondition extends Condition {
	/**
	 * Returns the value of the '<em><b>Day</b></em>' attribute.
	 * The literals are from the enumeration {@link offers.DateType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Day</em>' attribute.
	 * @see offers.DateType
	 * @see #setDay(DateType)
	 * @see offers.OffersPackage#getDateCondition_Day()
	 * @model
	 * @generated
	 */
	DateType getDay();

	/**
	 * Sets the value of the '{@link offers.DateCondition#getDay <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Day</em>' attribute.
	 * @see offers.DateType
	 * @see #getDay()
	 * @generated
	 */
	void setDay(DateType value);

} // DateCondition
