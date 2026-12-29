package petshop.interfaces;

// Defines a common discount rule for pets and supplies
public interface Discountable {

	public static final double DISCOUNT_RATE = 0.10;

	// Returns whether the item is eligible for the standard discount
    public abstract boolean discount();
}
