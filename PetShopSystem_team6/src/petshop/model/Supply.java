package petshop.model;

import petshop.interfaces.Discountable;
import petshop.exception.InsufficientStockException;

/** Base class for inventory items and their category-specific discount rules. */
public abstract class Supply implements Discountable {

    private final int supplyId;

    private String name;

    private double price;

    protected int stock;

    /** Initializes the common state of a concrete supply subtype. */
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

    /** Decreases stock after checking that the requested quantity is valid. */
    public void decreaseStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        if (amount > stock) {
            throw new InsufficientStockException("Not enough stock. Available: " + stock);
        }
        stock -= amount;
    }

    /** Returns the category of the concrete supply. */
    public abstract String getCategory();

    @Override
    public String toString() {
        return String.format("Supply #%d | %s (%s)\nUnit price: %.2f TL | Stock: %d",
                supplyId, name, getCategory(), price, stock);
    }

    /** Returns the unit price using the supply's polymorphic discount rule. */
    public static double calculateSalePrice(Supply supply) {
        Discountable item = supply;
        double price = supply.getPrice();
        if (item.discount()) {
            price *= 1 - Discountable.DISCOUNT_RATE;
        }
        return price;
    }
}
