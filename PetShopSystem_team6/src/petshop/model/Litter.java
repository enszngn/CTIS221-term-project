package petshop.model;

public class Litter extends Supply {

    private double weight;
    private String materialType;

    public Litter(String name, double price, int stock, double weight, String materialType) {
        super(name, price, stock);
        this.weight = weight;
        this.materialType = materialType;
    }

    public double getWeight() {
        return weight;
    }

    public String getMaterialType() {
        return materialType;
    }

    @Override
    public String getCategory() {
        return "Litter";
    }

    @Override
    public boolean discount() {
        return weight >= 10;
    }

    @Override
    public String toString() {
        return super.toString() + ", Weight= " + weight + " kg, Material= " + materialType;
    }
}
