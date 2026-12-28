package petshop.model;

import java.time.LocalDate;

// TODO: Auto-generated Javadoc
/**
 * The Class Food.
 */
public class Food extends Supply {

    /** The weight. */
    private double weight;
    
    /** The expiration date. */
    private String expirationDate;
    
    /** The target animal type. */
    private String targetAnimalType;

    /**
     * Instantiates a new food.
     *
     * @param name the name
     * @param price the price
     * @param stock the stock
     * @param weight the weight
     * @param expirationDate the expiration date
     * @param targetAnimalType the target animal type
     */
    public Food(String name, double price, int stock, double weight, String expirationDate, String targetAnimalType) {
        super(name, price, stock);
        this.weight = weight;
        this.expirationDate = expirationDate;
        this.targetAnimalType = targetAnimalType;
    }

    /**
     * Gets the weight.
     *
     * @return the weight
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Gets the expiration date.
     *
     * @return the expiration date
     */
    public String getExpirationDate() {
        return expirationDate;
    }

    /**
     * Gets the target animal type.
     *
     * @return the target animal type
     */
    public String getTargetAnimalType() {
        return targetAnimalType;
    }

    /**
     * Checks if is expired.
     *
     * @return true, if is expired
     */
    public boolean isExpired() {
        return LocalDate.parse(expirationDate).isBefore(LocalDate.now());
    }

    /**
     * Gets the category.
     *
     * @return the category
     */
    @Override
    public String getCategory() {
        return "Food";
    }

    /**
     * Discount.
     *
     * @return true, if successful
     */
    @Override
    public boolean discount() {
        return !isExpired() && LocalDate.parse(expirationDate).isBefore(LocalDate.now().plusDays(30));
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nWeight= " + weight + " kg"
                + "\nExpires= " + expirationDate
                + "\nFor= " + targetAnimalType;
    }
}
