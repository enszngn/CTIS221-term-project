package petshop.model;

import petshop.exception.InsufficientStockException;
import petshop.interfaces.Discountable;

// Abstract superclass of Food, Litter and Toy.
// Every supply gets a unique ID from the static counter totalSupplyTypes.
public abstract class Supply implements Discountable {

    private static int totalSupplyTypes = 0;

    private final int supplyId;
    private String name;
    private double price;
    private int stock;

    // Creates a supply. The ID is the next value of totalSupplyTypes.
    // The data is NOT checked here; PetShopSystem.addSupply checks it.
    // Note: the ID is used even if addSupply rejects the supply, so IDs can have gaps.
    public Supply(String name, double price, int stock) {
        totalSupplyTypes++;
        this.supplyId = totalSupplyTypes;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Returns the unique ID.
    public int getSupplyId() {
        return supplyId;
    }

    // Returns the name.
    public String getName() {
        return name;
    }

    // Returns the unit price without the discount.
    public double getPrice() {
        return price;
    }

    // Changes the unit price.
    // Note: 0 or a negative price is not checked here. Old sales keep their price.
    public void setPrice(double price) {
        this.price = price;
    }

    // Returns how many are in stock.
    public int getStock() {
        return stock;
    }

    // Adds the amount to the stock.
    // The amount is not checked here; restockSupply checks it.
    // Note: a negative amount decreases the stock and can make it negative.
    public void increaseStock(int amount) {
        stock += amount;
    }

    // Removes the amount from the stock.
    // Error: throws InsufficientStockException (unchecked) if the amount is more than
    // the stock. The stock does not change in that case.
    // Note: amount equal to the stock is allowed (stock becomes 0).
    // A negative amount is not checked and increases the stock; sellSupply blocks this.
    public void decreaseStock(int amount) {
        if (amount > stock) {
            throw new InsufficientStockException("Not enough stock for " + name + ". Stock: " + stock);
        }
        stock -= amount;
    }

    // Returns price * stock.
    // Note: returns 0 when the stock is 0. Uses the normal price, not the discounted one.
    public double getInventoryValue() {
        return price * stock;
    }

    // Checks if the stock is less than or equal to the threshold.
    // Note: stock equal to the threshold counts as low stock.
    public boolean isLowStock(int threshold) {
        return stock <= threshold;
    }

    // Returns the category name.
    public abstract String getCategory();

    // Returns the supply's information as one line of text.
    @Override
    public String toString() {
        return "ID= " + supplyId + ", Name= " + name + ", Category= " + getCategory()
                + ", Price= " + price + " TL, Stock= " + stock;
    }

    // Returns how many supplies were created so far (including rejected and removed ones).
    public static int getTotalSupplyTypes() {
        return totalSupplyTypes;
    }

    // Changes the supply counter. The next supply gets amount + 1 as its ID.
    // Used while reading the text file, so the saved IDs do not change.
    public static void setTotalSupplyTypes(int amount) {
        totalSupplyTypes = amount;
    }
}
