package petshop.model;

/** Represents a registered customer; identity is determined by customer ID. */
public class Customer {
    private final int customerId;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    public Customer(int customerId, String firstName, String lastName, String phoneNumber) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Customer)) {
            return false;
        }
        return customerId == ((Customer) o).customerId;
    }

    @Override
    public int hashCode() {
        return customerId;
    }

    @Override
    public String toString() {
        return "Customer #" + customerId + " | " + getFullName() + "\nPhone: " + phoneNumber;
    }
}
