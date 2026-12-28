package petshop.model;

// TODO: Auto-generated Javadoc
/**
 * The Class Toy.
 */
public class Toy extends Supply {

    /** The material. */
    private String material;
    
    /** The recommended animal type. */
    private String recommendedAnimalType;

    /**
     * Instantiates a new toy.
     *
     * @param name the name
     * @param price the price
     * @param stock the stock
     * @param material the material
     * @param recommendedAnimalType the recommended animal type
     */
    public Toy(String name, double price, int stock, String material, String recommendedAnimalType) {
        super(name, price, stock);
        this.material = material;
        this.recommendedAnimalType = recommendedAnimalType;
    }

    /**
     * Gets the material.
     *
     * @return the material
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Gets the recommended animal type.
     *
     * @return the recommended animal type
     */
    public String getRecommendedAnimalType() {
        return recommendedAnimalType;
    }

    /**
     * Gets the category.
     *
     * @return the category
     */
    @Override
    public String getCategory() {
        return "Toy";
    }

    /**
     * Discount.
     *
     * @return true, if successful
     */
    @Override
    public boolean discount() {
        return getStock() > 20;
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nMaterial= " + material
                + "\nFor= " + recommendedAnimalType;
    }
}
