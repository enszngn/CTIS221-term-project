package petshop.model;

import petshop.interfaces.Discountable;
import petshop.exception.InsufficientStockException;

/** Base class for inventory items and their category-specific discount rules. */
public abstract class Supply implements Discountable {

    private final int supplyId;

    private String name;

    private double price;

    protected int stock;
    
    public Supply(int supplyId, String name, double price, int stock) {
        this.supplyId = supplyId;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getSupplyId() {
        return supplyId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void increaseStock(int amount) {
        stock += amount;
    }

    public void decreaseStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        if (amount > stock) {
            throw new InsufficientStockException("Not enough stock. Available: " + stock);
        }
        stock -= amount;
    }

    public abstract String getCategory();

    @Override
    public String toString() {
        return "Supply #" + supplyId + " | " + name + "(" + getCategory() + ")\nUnit price: " + price + " TL | Stock: " + stock;
    }

    public static double calculateSalePrice(Supply supply) {
        Discountable item = supply;
        double price = supply.getPrice();
        if (item.discount()) {
            price *= 1 - Discountable.DISCOUNT_RATE;
        }
        return price;
    }
}
