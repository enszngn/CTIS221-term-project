package petshop.model;

import petshop.interfaces.Discountable;

// TODO: Auto-generated Javadoc
/**
 * The Class Supply.
 */
public abstract class Supply implements Discountable {

    /** The total supply types. */
    private static int totalSupplyTypes = 0;

    /** The supply id. */
    private final int supplyId;
    
    /** The name. */
    private String name;
    
    /** The price. */
    private double price;
    
    /** The stock. */
    private int stock;

    /**
     * Instantiates a new supply.
     *
     * @param name the name
     * @param price the price
     * @param stock the stock
     */
    public Supply(String name, double price, int stock) {
        totalSupplyTypes++;
        this.supplyId = totalSupplyTypes;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    /**
     * Gets the supply id.
     *
     * @return the supply id
     */
    public int getSupplyId() {
        return supplyId;
    }

    /**
     * Gets the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the price.
     *
     * @return the price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price.
     *
     * @param price the new price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Gets the stock.
     *
     * @return the stock
     */
    public int getStock() {
        return stock;
    }

    /**
     * Increase stock.
     *
     * @param amount the amount
     */
    public void increaseStock(int amount) {
        stock += amount;
    }

    /**
     * Decrease stock.
     *
     * @param amount the amount
     */
    public void decreaseStock(int amount) {
        if (amount > stock) {
            throw new IllegalStateException("Not enough stock for " + name + ". Stock: " + stock);
        }
        stock -= amount;
    }

    /**
     * Gets the inventory value.
     *
     * @return the inventory value
     */
    public double getInventoryValue() {
        return price * stock;
    }

    /**
     * Checks if is low stock.
     *
     * @param threshold the threshold
     * @return true, if is low stock
     */
    public boolean isLowStock(int threshold) {
        return stock <= threshold;
    }

    /**
     * Gets the category.
     *
     * @return the category
     */
    public abstract String getCategory();

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return "ID= " + supplyId
                + "\nName= " + name
                + "\nCategory= " + getCategory()
                + "\nPrice= " + price + " TL"
                + "\nStock= " + stock;
    }

    /**
     * Gets the total supply types.
     *
     * @return the total supply types
     */
    public static int getTotalSupplyTypes() {
        return totalSupplyTypes;
    }

    /**
     * Sets the total supply types.
     *
     * @param amount the new total supply types
     */
    public static void setTotalSupplyTypes(int amount) {
        totalSupplyTypes = amount;
    }
}
