package petshop.model;

import petshop.interfaces.Discountable;

public class Adoption {

    private static int count = 0;

    private final int adoptionId;
    private Pet pet;
    private Customer customer;
    private String adoptionDate;
    private double adoptionFee;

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

    public int getAdoptionId() {
        return adoptionId;
    }

    public Pet getPet() {
        return pet;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getAdoptionDate() {
        return adoptionDate;
    }

    public double getAdoptionFee() {
        return adoptionFee;
    }

    public void setAdoptionFee(double adoptionFee) {
        this.adoptionFee = adoptionFee;
    }

    @Override
    public String toString() {
        return "Adoption ID= " + adoptionId + ", Date= " + adoptionDate + ", Customer= " + customer.getFullName()
                + ", Pet= " + pet.getName() + " (" + pet.getSpecies() + "), Fee= " + adoptionFee + " TL";
    }

    public static void setCount(int amount) {
        count = amount;
    }
}
