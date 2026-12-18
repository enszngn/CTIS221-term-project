package petshop.model;

import java.time.LocalDate;

// Food is-a Supply.
public class Food extends Supply {

    private double weight;
    private String expirationDate; // yyyy-MM-dd
    private String targetAnimalType;

    // Creates a food item.
    // The date is not checked here; the GUI checks the format first.
    // A wrong format causes an error later in isExpired() and discount().
    // Note: an already expired food can be created and added, but it cannot be sold.
    public Food(String name, double price, int stock, double weight, String expirationDate, String targetAnimalType) {
        super(name, price, stock);
        this.weight = weight;
        this.expirationDate = expirationDate;
        this.targetAnimalType = targetAnimalType;
    }

    // Returns the weight in kg.
    public double getWeight() {
        return weight;
    }

    // Returns the expiration date.
    public String getExpirationDate() {
        return expirationDate;
    }

    // Returns the animal type the food is for.
    public String getTargetAnimalType() {
        return targetAnimalType;
    }

    // Checks if the expiration date has passed.
    // Error: if the date is not in yyyy-MM-dd format, it gives an error.
    // Note: food that expires today is NOT expired yet.
    public boolean isExpired() {
        return LocalDate.parse(expirationDate).isBefore(LocalDate.now());
    }

    // Returns the category name.
    @Override
    public String getCategory() {
        return "Food";
    }

    // Food that expires in the next 30 days (and is not expired yet) gets a discount.
    // Error: if the date is not in yyyy-MM-dd format, it gives an error.
    // Note: expired food gets no discount (it cannot be sold anyway).
    // Food expiring exactly 30 days from today gets no discount.
    @Override
    public boolean discount() {
        return !isExpired() && LocalDate.parse(expirationDate).isBefore(LocalDate.now().plusDays(30));
    }

    // Returns the supply info plus the food's own fields.
    @Override
    public String toString() {
        return super.toString() + ", Weight= " + weight + " kg, Expires= " + expirationDate + ", For= " + targetAnimalType;
    }
}
