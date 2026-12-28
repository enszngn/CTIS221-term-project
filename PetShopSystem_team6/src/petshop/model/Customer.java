package petshop.model;

public class Customer {

    private static int totalCustomers = 0;

    private final int customerId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private int loyaltyPoints;

    public Customer(String firstName, String lastName, String phoneNumber, String email) {
        totalCustomers++;
        this.customerId = totalCustomers;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.loyaltyPoints = 0;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phone) {
        this.phoneNumber = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void addLoyaltyPoints(int points) {
        loyaltyPoints += points;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Customer)) {
            return false;
        }
        return email.equalsIgnoreCase(((Customer) o).email);
    }

    @Override
    public int hashCode() {
        return email.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return "ID= " + customerId + ", Name= " + getFullName() + ", Phone= " + phoneNumber
                + ", E-mail= " + email + ", Points= " + loyaltyPoints;
    }

    public static int getTotalCustomers() {
        return totalCustomers;
    }

    public static void setTotalCustomers(int amount) {
        totalCustomers = amount;
    }
}
