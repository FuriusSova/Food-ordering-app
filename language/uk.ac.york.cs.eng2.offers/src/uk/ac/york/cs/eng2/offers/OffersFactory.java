/**
 */
package uk.ac.york.cs.eng2.offers;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see uk.ac.york.cs.eng2.offers.OffersPackage
 * @generated
 */
public interface OffersFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	OffersFactory eINSTANCE = uk.ac.york.cs.eng2.offers.impl.OffersFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Model</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Model</em>'.
	 * @generated
	 */
	Model createModel();

	/**
	 * Returns a new object of class '<em>Product</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Product</em>'.
	 * @generated
	 */
	Product createProduct();

	/**
	 * Returns a new object of class '<em>Category</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Category</em>'.
	 * @generated
	 */
	Category createCategory();

	/**
	 * Returns a new object of class '<em>Tag</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Tag</em>'.
	 * @generated
	 */
	Tag createTag();

	/**
	 * Returns a new object of class '<em>Offer Rule</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Offer Rule</em>'.
	 * @generated
	 */
	OfferRule createOfferRule();

	/**
	 * Returns a new object of class '<em>Minimum Order Price Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Minimum Order Price Condition</em>'.
	 * @generated
	 */
	MinimumOrderPriceCondition createMinimumOrderPriceCondition();

	/**
	 * Returns a new object of class '<em>Maximum Order Count Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Maximum Order Count Condition</em>'.
	 * @generated
	 */
	MaximumOrderCountCondition createMaximumOrderCountCondition();

	/**
	 * Returns a new object of class '<em>Product Tag Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Product Tag Condition</em>'.
	 * @generated
	 */
	ProductTagCondition createProductTagCondition();

	/**
	 * Returns a new object of class '<em>Specific Product Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Specific Product Condition</em>'.
	 * @generated
	 */
	SpecificProductCondition createSpecificProductCondition();

	/**
	 * Returns a new object of class '<em>Date Condition</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Date Condition</em>'.
	 * @generated
	 */
	DateCondition createDateCondition();

	/**
	 * Returns a new object of class '<em>Discount Percentage Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Discount Percentage Action</em>'.
	 * @generated
	 */
	DiscountPercentageAction createDiscountPercentageAction();

	/**
	 * Returns a new object of class '<em>Fixed Amount Discount Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Fixed Amount Discount Action</em>'.
	 * @generated
	 */
	FixedAmountDiscountAction createFixedAmountDiscountAction();

	/**
	 * Returns a new object of class '<em>Fixed Price Bundle Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Fixed Price Bundle Action</em>'.
	 * @generated
	 */
	FixedPriceBundleAction createFixedPriceBundleAction();

	/**
	 * Returns a new object of class '<em>Free Product Action</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Free Product Action</em>'.
	 * @generated
	 */
	FreeProductAction createFreeProductAction();

	/**
	 * Returns a new object of class '<em>Rule Trigger</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Rule Trigger</em>'.
	 * @generated
	 */
	RuleTrigger createRuleTrigger();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	OffersPackage getOffersPackage();

} //OffersFactory
