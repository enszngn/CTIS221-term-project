package petshop.model;

// TODO: Auto-generated Javadoc
/**
 * The Class Litter.
 */
public class Litter extends Supply {

    /** The weight. */
    private double weight;
    
    /** The material type. */
    private String materialType;

    /**
     * Instantiates a new litter.
     *
     * @param name the name
     * @param price the price
     * @param stock the stock
     * @param weight the weight
     * @param materialType the material type
     */
    public Litter(String name, double price, int stock, double weight, String materialType) {
        super(name, price, stock);
        this.weight = weight;
        this.materialType = materialType;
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
     * Gets the material type.
     *
     * @return the material type
     */
    public String getMaterialType() {
        return materialType;
    }

    /**
     * Gets the category.
     *
     * @return the category
     */
    @Override
    public String getCategory() {
        return "Litter";
    }

    /**
     * Discount.
     *
     * @return true, if successful
     */
    @Override
    public boolean discount() {
        return weight >= 10;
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
                + "\nMaterial= " + materialType;
    }
}
