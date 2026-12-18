package petshop.model;

// Toy is-a Supply.
public class Toy extends Supply {

    private String material;
    private String recommendedAnimalType;

    // Creates a toy.
    // The values are not checked here.
    public Toy(String name, double price, int stock, String material, String recommendedAnimalType) {
        super(name, price, stock);
        this.material = material;
        this.recommendedAnimalType = recommendedAnimalType;
    }

    // Returns the material.
    public String getMaterial() {
        return material;
    }

    // Returns the recommended animal type.
    public String getRecommendedAnimalType() {
        return recommendedAnimalType;
    }

    // Returns the category name.
    @Override
    public String getCategory() {
        return "Toy";
    }

    // Toys with more than 20 in stock get a discount.
    // Note: exactly 20 gets no discount. The result changes when the stock changes,
    // and in a sale it is checked after the stock is decreased.
    @Override
    public boolean discount() {
        return getStock() > 20;
    }

    // Returns the supply info plus the toy's own fields.
    @Override
    public String toString() {
        return super.toString() + ", Material= " + material + ", For= " + recommendedAnimalType;
    }
}
