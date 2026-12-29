package petshop.model;

// Stores the quantity and actual price paid for a supply sale
public class Sale {

    private static int count = 0;

    private final int saleId;
    
    // has-a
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
        this.unitPrice = Supply.calculateSalePrice(supply);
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

    // Returns the total amount paid using the recorded unit price.
    public double calculateTotal() {
        return unitPrice * quantity;
    }

    @Override
    public String toString() {
        return "Sale #" + saleId + " | " + saleDate
                + "\nCustomer #" + customer.getCustomerId() + ": " + customer.getFullName()
                + "\nSupply #" + supply.getSupplyId() + ": " + supply.getName()
                + "\nQuantity: " + quantity + " | Unit price paid: " + unitPrice
                + " TL | Total: " + calculateTotal() + " TL";
    }

    public static void setCount(int amount) {
        count = amount;
    }
}
