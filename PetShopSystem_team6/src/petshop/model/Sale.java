package petshop.model;

import petshop.interfaces.Discountable;

// A sale. Sale has-a Customer and has-a Supply.
public class Sale {

    private static int count = 0; // used to create sale IDs

    private final int saleId;
    private Customer customer;
    private Supply supply;
    private int quantity;
    private String saleDate;
    private double unitPrice;

    // Creates a sale. The unit price is saved now: if the supply has a discount,
    // the price is 10% lower.
    // Nothing is checked here;
    // sellSupply checks the stock and the quantity.
    // Note: later price changes of the supply do not change this sale.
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

    // Returns the sale ID.
    public int getSaleId() {
        return saleId;
    }

    // Returns the buyer.
    public Customer getCustomer() {
        return customer;
    }

    // Returns the sold supply.
    public Supply getSupply() {
        return supply;
    }

    // Returns how many were sold.
    public int getQuantity() {
        return quantity;
    }

    // Returns the sale date.
    public String getSaleDate() {
        return saleDate;
    }

    // Returns the price of one item in this sale (with the discount if there was one).
    public double getUnitPrice() {
        return unitPrice;
    }

    // Changes the unit price. Used while reading the text file, so an old sale keeps its price.
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    // Returns unit price * quantity.
    public double calculateTotal() {
        return unitPrice * quantity;
    }

    // Returns the sale as one line of text.
    @Override
    public String toString() {
        return "Sale ID= " + saleId + ", Date= " + saleDate + ", Customer= " + customer.getFullName()
                + ", Supply= " + supply.getName() + ", Quantity= " + quantity + ", Total= " + calculateTotal() + " TL";
    }

    // Changes the sale counter. The next sale gets amount + 1 as its ID.
    // Used while reading the text file, so the saved IDs do not change.
    public static void setCount(int amount) {
        count = amount;
    }
}
