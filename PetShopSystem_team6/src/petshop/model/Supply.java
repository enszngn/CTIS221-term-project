package petshop.model;

import petshop.exception.InsufficientStockException;
import petshop.interfaces.Discountable;

public abstract class Supply implements Discountable {

    private static int totalSupplyTypes = 0;

    private final int supplyId;
    private String name;
    private double price;
    private int stock;

    public Supply(String name, double price, int stock) {
        totalSupplyTypes++;
        this.supplyId = totalSupplyTypes;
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

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void increaseStock(int amount) {
        stock += amount;
    }

    public void decreaseStock(int amount) {
        if (amount > stock) {
            throw new InsufficientStockException("Not enough stock for " + name + ". Stock: " + stock);
        }
        stock -= amount;
    }

    public double getInventoryValue() {
        return price * stock;
    }

    public boolean isLowStock(int threshold) {
        return stock <= threshold;
    }

    public abstract String getCategory();

    @Override
    public String toString() {
        return "ID= " + supplyId + ", Name= " + name + ", Category= " + getCategory()
                + ", Price= " + price + " TL, Stock= " + stock;
    }

    public static int getTotalSupplyTypes() {
        return totalSupplyTypes;
    }

    public static void setTotalSupplyTypes(int amount) {
        totalSupplyTypes = amount;
    }
}
