package petshop.model;

import petshop.interfaces.Discountable;

/** Base class for pets; each species defines its own care cost and discount rule. */
public abstract class Pet implements Comparable<Pet>, Discountable {

    private final int petId;

    private String name;

    protected int age;

    private String gender;

    private String breed;

    private double adoptionFee;

    private boolean adopted;

    public Pet(int petId, String name, int age, String gender, String breed, double adoptionFee) {
        this.petId = petId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.breed = breed;
        this.adoptionFee = adoptionFee;
        this.adopted = false;
    }

    public int getPetId() {
        return petId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getBreed() {
        return breed;
    }

    public double getAdoptionFee() {
        return adoptionFee;
    }

    public boolean isAdopted() {
        return adopted;
    }

    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    // Returns the species-specific monthly care cost
    public abstract double calculateCareCost();

    // Returns the species name used by the reports
    public abstract String getSpecies();

    //Compares pet names case insensitively
    @Override
    public int compareTo(Pet other) {
        return name.compareToIgnoreCase(other.name);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Pet)) {
            return false;
        }
        return petId == ((Pet) o).petId;
    }

    @Override
    public int hashCode() {
        return petId;
    }

    @Override
    public String toString() {
    	String status;

    	if (adopted)
    	    status = "Adopted";
    	else
    	    status = "Available";

    	return "Pet #" + petId + " | " + name + " (" + getSpecies() + ")"
    	        + "\nBreed: " + breed + " | Age: " + age + " years | Gender: " + gender
    	        + "\nAdoption fee: " + adoptionFee + " TL | Status: " + status
    	        + "\nMonthly care: " + calculateCareCost() + " TL";
    }

}
