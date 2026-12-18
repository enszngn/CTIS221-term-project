package petshop.interfaces;

// Interface used for polymorphism: pets and supplies can have a discount.
// PetShopSystem.applyDiscounts() checks all of them as Discountable.
public interface Discountable {

    // Discount rate for all items: 10%.
    double DISCOUNT_RATE = 0.10;

    // Tells whether this item gets a discount. Each class has its own rule.
    // It does NOT change the price; the price is lowered when the item is sold or adopted.
    boolean discount();
}
