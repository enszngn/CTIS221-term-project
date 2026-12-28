package petshop.model;

import petshop.interfaces.Discountable;

public class Sale {

    private static int count = 0;

    private final int saleId;
    private Customer customer;
    private Supply supply;
    private int quantity;
    private String saleDate;
    private double unitPrice;

    public Sale(Customer customer, Supply supply, int quantity, String saleDate) {
        count++;
        this.saleId = count;
        this.customer = customer;
        this.supply = supply;
        this.quantity = quantity;
        this.saleDate = saleDate;
        this.unitPrice = supply.getPrice();
        if (supply.discount()) {
            unitPrice = unitPrice * (1 - Discountable.DISCOUNT_RATE);
        }
    }

    public int getSaleId() {
        return saleId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Supply getSupply() {
        return supply;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getSaleDate() {
        return saleDate;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double calculateTotal() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return "Sale ID= " + saleId + ", Date= " + saleDate + ", Customer= " + customer.getFullName()
                + ", Supply= " + supply.getName() + ", Quantity= " + quantity + ", Total= " + calculateTotal() + " TL";
    }

    public static void setCount(int amount) {
        count = amount;
    }
}
