package petshop.model;

// TODO: Auto-generated Javadoc
/**
 * The Class Customer.
 */
public class Customer {

    /** The total customers. */
    private static int totalCustomers = 0;

    /** The customer id. */
    private final int customerId;
    
    /** The first name. */
    private String firstName;
    
    /** The last name. */
    private String lastName;
    
    /** The phone number. */
    private String phoneNumber;
    
    /** The email. */
    private String email;
    
    /** The loyalty points. */
    private int loyaltyPoints;

    /**
     * Instantiates a new customer.
     *
     * @param firstName the first name
     * @param lastName the last name
     * @param phoneNumber the phone number
     * @param email the email
     */
    public Customer(String firstName, String lastName, String phoneNumber, String email) {
        totalCustomers++;
        this.customerId = totalCustomers;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.loyaltyPoints = 0;
    }

    /**
     * Gets the customer id.
     *
     * @return the customer id
     */
    public int getCustomerId() {
        return customerId;
    }

    /**
     * Gets the first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets the last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets the full name.
     *
     * @return the full name
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Gets the phone number.
     *
     * @return the phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the phone number.
     *
     * @param phone the new phone number
     */
    public void setPhoneNumber(String phone) {
        this.phoneNumber = phone;
    }

    /**
     * Gets the email.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email.
     *
     * @param email the new email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the loyalty points.
     *
     * @return the loyalty points
     */
    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    /**
     * Adds the loyalty points.
     *
     * @param points the points
     */
    public void addLoyaltyPoints(int points) {
        loyaltyPoints += points;
    }

    /**
     * Equals.
     *
     * @param o the o
     * @return true, if successful
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Customer)) {
            return false;
        }
        return email.equalsIgnoreCase(((Customer) o).email);
    }

    /**
     * Hash code.
     *
     * @return the int
     */
    @Override
    public int hashCode() {
        return email.toLowerCase().hashCode();
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return "ID= " + customerId
                + "\nName= " + getFullName()
                + "\nPhone= " + phoneNumber
                + "\nE-mail= " + email
                + "\nPoints= " + loyaltyPoints;
    }

    /**
     * Gets the total customers.
     *
     * @return the total customers
     */
    public static int getTotalCustomers() {
        return totalCustomers;
    }

    /**
     * Sets the total customers.
     *
     * @param amount the new total customers
     */
    public static void setTotalCustomers(int amount) {
        totalCustomers = amount;
    }
}
