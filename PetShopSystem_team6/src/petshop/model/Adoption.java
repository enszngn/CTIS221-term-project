package petshop.model;

import petshop.interfaces.Discountable;

// TODO: Auto-generated Javadoc
/**
 * The Class Adoption.
 */
public class Adoption {

    /** The count. */
    private static int count = 0;

    /** The adoption id. */
    private final int adoptionId;
    
    /** The pet. */
    private Pet pet;
    
    /** The customer. */
    private Customer customer;
    
    /** The adoption date. */
    private String adoptionDate;
    
    /** The adoption fee. */
    private double adoptionFee;

    /**
     * Instantiates a new adoption.
     *
     * @param pet the pet
     * @param customer the customer
     * @param adoptionDate the adoption date
     */
    public Adoption(Pet pet, Customer customer, String adoptionDate) {
        count++;
        this.adoptionId = count;
        this.pet = pet;
        this.customer = customer;
        this.adoptionDate = adoptionDate;
        this.adoptionFee = pet.getAdoptionFee();
        if (pet.discount()) {
            adoptionFee = adoptionFee * (1 - Discountable.DISCOUNT_RATE);
        }
    }

    /**
     * Gets the adoption id.
     *
     * @return the adoption id
     */
    public int getAdoptionId() {
        return adoptionId;
    }

    /**
     * Gets the pet.
     *
     * @return the pet
     */
    public Pet getPet() {
        return pet;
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
     * Gets the adoption date.
     *
     * @return the adoption date
     */
    public String getAdoptionDate() {
        return adoptionDate;
    }

    /**
     * Gets the adoption fee.
     *
     * @return the adoption fee
     */
    public double getAdoptionFee() {
        return adoptionFee;
    }

    /**
     * Sets the adoption fee.
     *
     * @param adoptionFee the new adoption fee
     */
    public void setAdoptionFee(double adoptionFee) {
        this.adoptionFee = adoptionFee;
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return "Adoption ID= " + adoptionId
                + "\nDate= " + adoptionDate
                + "\nCustomer= " + customer.getFullName()
                + "\nPet= " + pet.getName() + " (" + pet.getSpecies() + ")"
                + "\nFee= " + adoptionFee + " TL";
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
