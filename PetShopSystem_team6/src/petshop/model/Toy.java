package petshop.model;

public class Toy extends Supply {

    private String material;
    private String recommendedAnimalType;

    public Toy(String name, double price, int stock, String material, String recommendedAnimalType) {
        super(name, price, stock);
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
        return getStock() > 20;
    }

    @Override
    public String toString() {
        return super.toString() + ", Material= " + material + ", For= " + recommendedAnimalType;
    }
}
