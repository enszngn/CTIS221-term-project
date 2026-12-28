package petshop.interfaces;

// TODO: Auto-generated Javadoc
/**
 * The Interface Discountable.
 */
public interface Discountable {

    /** The discount rate. */
    double DISCOUNT_RATE = 0.10;

    /**
     * Discount.
     *
     * @return true, if successful
     */
    boolean discount();
}
