package petshop.model;

import java.time.LocalDate;

public class Food extends Supply {

    private double weight;
    private String expirationDate;
    private String targetAnimalType;

    public Food(String name, double price, int stock, double weight, String expirationDate, String targetAnimalType) {
        super(name, price, stock);
        this.weight = weight;
        this.expirationDate = expirationDate;
        this.targetAnimalType = targetAnimalType;
    }

    public double getWeight() {
        return weight;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public String getTargetAnimalType() {
        return targetAnimalType;
    }

    public boolean isExpired() {
        return LocalDate.parse(expirationDate).isBefore(LocalDate.now());
    }

    @Override
    public String getCategory() {
        return "Food";
    }

    @Override
    public boolean discount() {
        return !isExpired() && LocalDate.parse(expirationDate).isBefore(LocalDate.now().plusDays(30));
    }

    @Override
    public String toString() {
        return super.toString() + ", Weight= " + weight + " kg, Expires= " + expirationDate + ", For= " + targetAnimalType;
    }
}
