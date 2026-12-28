package petshop.model;

import petshop.interfaces.Discountable;

// TODO: Auto-generated Javadoc
/**
 * The Class Sale.
 */
public class Sale {

    /** The count. */
    private static int count = 0;

    /** The sale id. */
    private final int saleId;
    
    /** The customer. */
    private Customer customer;
    
    /** The supply. */
    private Supply supply;
    
    /** The quantity. */
    private int quantity;
    
    /** The sale date. */
    private String saleDate;
    
    /** The unit price. */
    private double unitPrice;

    /**
     * Instantiates a new sale.
     *
     * @param customer the customer
     * @param supply the supply
     * @param quantity the quantity
     * @param saleDate the sale date
     */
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

    /**
     * Gets the sale id.
     *
     * @return the sale id
     */
    public int getSaleId() {
        return saleId;
    }

    /**
     * Gets the customer.
     *
     * @return the customer
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Gets the supply.
     *
     * @return the supply
     */
    public Supply getSupply() {
        return supply;
    }

    /**
     * Gets the quantity.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Gets the sale date.
     *
     * @return the sale date
     */
    public String getSaleDate() {
        return saleDate;
    }

    /**
     * Gets the unit price.
     *
     * @return the unit price
     */
    public double getUnitPrice() {
        return unitPrice;
    }

    /**
     * Sets the unit price.
     *
     * @param unitPrice the new unit price
     */
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    /**
     * Calculate total.
     *
     * @return the double
     */
    public double calculateTotal() {
        return unitPrice * quantity;
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return "Sale ID= " + saleId
                + "\nDate= " + saleDate
                + "\nCustomer= " + customer.getFullName()
                + "\nSupply= " + supply.getName()
                + "\nQuantity= " + quantity
                + "\nTotal= " + calculateTotal() + " TL";
    }

    /**
     * Sets the count.
     *
     * @param amount the new count
     */
    public static void setCount(int amount) {
        count = amount;
    }
}
