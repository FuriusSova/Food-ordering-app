/**
 */
package offers;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Product Tag Condition</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link offers.ProductTagCondition#getRequiredTag <em>Required Tag</em>}</li>
 * </ul>
 *
 * @see offers.OffersPackage#getProductTagCondition()
 * @model
 * @generated
 */
public interface ProductTagCondition extends Condition {
	/**
	 * Returns the value of the '<em><b>Required Tag</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Required Tag</em>' reference.
	 * @see #setRequiredTag(Tag)
	 * @see offers.OffersPackage#getProductTagCondition_RequiredTag()
	 * @model
	 * @generated
	 */
	Tag getRequiredTag();

	/**
	 * Sets the value of the '{@link offers.ProductTagCondition#getRequiredTag <em>Required Tag</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Required Tag</em>' reference.
	 * @see #getRequiredTag()
	 * @generated
	 */
	void setRequiredTag(Tag value);

} // ProductTagCondition
