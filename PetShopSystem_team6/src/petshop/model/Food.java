package petshop.model;

import java.time.LocalDate;

/** Represents pet food with weight, target animal and expiration date. */
public class Food extends Supply {

    private double weight;

    private String expirationDate;

    private String targetAnimalType;

    public Food(int supplyId, String name, double price, int stock, double weight, String expirationDate, String targetAnimalType) {
        super(supplyId, name, price, stock);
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
    	String status = "";

    	if (isExpired())
    	    status = " (Expired)";

    	return super.toString() + "\nWeight: " + weight + " kg | Expiry: " + expirationDate
    	        + status + " | For: " + targetAnimalType;
    }
}
