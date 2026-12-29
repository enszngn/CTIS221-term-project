package petshop.model;

/** Represents a toy and its stock-based discount rule. */
public class Toy extends Supply {

    private static final int DISCOUNT_STOCK_LIMIT = 20;

    private String material;

    private String recommendedAnimalType;

    public Toy(int supplyId, String name, double price, int stock, String material, String recommendedAnimalType) {
        super(supplyId, name, price, stock);
        this.material = material;
        this.recommendedAnimalType = recommendedAnimalType;
    }

    public String getMaterial() {
        return material;
    }

    public String getRecommendedAnimalType() {
        return recommendedAnimalType;
    }

    @Override
    public String getCategory() {
        return "Toy";
    }

    @Override
    public boolean discount() {
        return stock > DISCOUNT_STOCK_LIMIT;
    }

    @Override
    public String toString() {
        return super.toString() + "\nMaterial: " + material + " | For: " + recommendedAnimalType;
    }
}
