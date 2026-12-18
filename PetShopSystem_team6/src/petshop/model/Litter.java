package petshop.model;

// Litter is-a Supply.
public class Litter extends Supply {

    private double weight;
    private String materialType;

    // Creates a litter item.
    // The values are not checked here.
    public Litter(String name, double price, int stock, double weight, String materialType) {
        super(name, price, stock);
        this.weight = weight;
        this.materialType = materialType;
    }

    // Returns the weight in kg.
    public double getWeight() {
        return weight;
    }

    // Returns the material type.
    public String getMaterialType() {
        return materialType;
    }

    // Returns the category name.
    @Override
    public String getCategory() {
        return "Litter";
    }

    // Big bags (10 kg or more) get a discount.
    // Note: exactly 10 kg gets the discount.
    @Override
    public boolean discount() {
        return weight >= 10;
    }

    // Returns the supply info plus the litter's own fields.
    @Override
    public String toString() {
        return super.toString() + ", Weight= " + weight + " kg, Material= " + materialType;
    }
}
