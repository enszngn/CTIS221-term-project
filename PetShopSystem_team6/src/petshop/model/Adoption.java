package petshop.model;

import petshop.interfaces.Discountable;

// An adoption. Adoption has-a Pet and has-a Customer.
public class Adoption {

    private static int count = 0; // used to create adoption IDs

    private final int adoptionId;
    private Pet pet;
    private Customer customer;
    private String adoptionDate;
    private double adoptionFee;

    // Creates an adoption. The fee is saved now: if the pet has a discount,
    // the fee is 10% lower.
    // Nothing is checked here;
    // adoptPet checks that the pet is not adopted.
    // Note: later fee changes of the pet do not change this adoption.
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

    // Returns the adoption ID.
    public int getAdoptionId() {
        return adoptionId;
    }

    // Returns the adopted pet.
    public Pet getPet() {
        return pet;
    }

    // Returns the new owner.
    public Customer getCustomer() {
        return customer;
    }

    // Returns the adoption date.
    public String getAdoptionDate() {
        return adoptionDate;
    }

    // Returns the fee that was paid (with the discount if there was one).
    public double getAdoptionFee() {
        return adoptionFee;
    }

    // Changes the fee. Used while reading the text file, so an old adoption keeps its fee.
    public void setAdoptionFee(double adoptionFee) {
        this.adoptionFee = adoptionFee;
    }

    // Returns the adoption as one line of text.
    @Override
    public String toString() {
        return "Adoption ID= " + adoptionId + ", Date= " + adoptionDate + ", Customer= " + customer.getFullName()
                + ", Pet= " + pet.getName() + " (" + pet.getSpecies() + "), Fee= " + adoptionFee + " TL";
    }

    // Changes the adoption counter. The next adoption gets amount + 1 as its ID.
    // Used while reading the text file, so the saved IDs do not change.
    public static void setCount(int amount) {
        count = amount;
    }
}
