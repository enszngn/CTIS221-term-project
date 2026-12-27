package petshop.model;

// Customer of the shop. Two customers are equal if their e-mails are equal,
// so the same e-mail cannot be added twice to the HashSet.
public class Customer {

    private static int totalCustomers = 0;

    private final int customerId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private int loyaltyPoints;

    // Creates a customer with 0 loyalty points. The ID is the next value of totalCustomers.
    // The data is NOT checked here; PetShopSystem.addCustomer checks it.
    // Note: the ID is used even if the customer is rejected.
    public Customer(String firstName, String lastName, String phoneNumber, String email) {
        totalCustomers++;
        this.customerId = totalCustomers;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.loyaltyPoints = 0;
    }

    // Returns the unique ID.
    public int getCustomerId() {
        return customerId;
    }

    // Returns the first name.
    public String getFirstName() {
        return firstName;
    }

    // Returns the last name.
    public String getLastName() {
        return lastName;
    }

    // Returns "firstName lastName".
    // Note: if both names are empty, the result is a single space " ".
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Returns the phone number.
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Changes the phone number.
    // The value is not checked.
    public void setPhoneNumber(String phone) {
        this.phoneNumber = phone;
    }

    // Returns the e-mail.
    public String getEmail() {
        return email;
    }

    // Changes the e-mail.
    // The value is not checked.
    // Note: the e-mail is used in equals/hashCode. Changing it while the customer
    // is in the HashSet can make the set find the wrong customer or no customer.
    public void setEmail(String email) {
        this.email = email;
    }

    // Returns the loyalty points.
    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    // Adds loyalty points.
    // Note: a negative value is not checked and decreases the points.
    public void addLoyaltyPoints(int points) {
        loyaltyPoints += points;
    }

    // Two customers are equal if their e-mails are equal. Case is ignored.
    // Returns false for null or for an object that is not a Customer.
    // Note: "Ali@Mail.com" and "ali@mail.com" are the same customer.
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Customer)) {
            return false;
        }
        return email.equalsIgnoreCase(((Customer) o).email);
    }

    // Returns the hash code of the lower case e-mail, so it matches equals().
    @Override
    public int hashCode() {
        return email.toLowerCase().hashCode();
    }

    // Returns the customer's information as one line of text.
    @Override
    public String toString() {
        return "ID= " + customerId + ", Name= " + getFullName() + ", Phone= " + phoneNumber
                + ", E-mail= " + email + ", Points= " + loyaltyPoints;
    }

    // Returns how many customers were created so far (including rejected ones).
    public static int getTotalCustomers() {
        return totalCustomers;
    }

    // Changes the customer counter. The next customer gets amount + 1 as its ID.
    // Used while reading the text file, so the saved IDs do not change.
    public static void setTotalCustomers(int amount) {
        totalCustomers = amount;
    }
}
