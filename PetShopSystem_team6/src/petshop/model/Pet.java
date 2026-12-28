package petshop.model;

import java.util.ArrayList;

import petshop.interfaces.Discountable;

// TODO: Auto-generated Javadoc
/**
 * The Class Pet.
 */
public abstract class Pet implements Comparable<Pet>, Discountable {

    /** The total pets. */
    private static int totalPets = 0;

    /** The pet id. */
    private final int petId;
    
    /** The name. */
    private String name;
    
    /** The age. */
    private int age;
    
    /** The gender. */
    private String gender;
    
    /** The breed. */
    private String breed;
    
    /** The adoption fee. */
    private double adoptionFee;
    
    /** The adopted. */
    private boolean adopted;
    
    /** The vaccinations. */
    private ArrayList<Vaccination> vaccinations = new ArrayList<Vaccination>();

    /**
     * Instantiates a new pet.
     *
     * @param name the name
     * @param age the age
     * @param gender the gender
     * @param breed the breed
     * @param adoptionFee the adoption fee
     */
    public Pet(String name, int age, String gender, String breed, double adoptionFee) {
        totalPets++;
        this.petId = totalPets;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.breed = breed;
        this.adoptionFee = adoptionFee;
        this.adopted = false;
    }

    /**
     * Gets the pet id.
     *
     * @return the pet id
     */
    public int getPetId() {
        return petId;
    }

    /**
     * Gets the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the age.
     *
     * @return the age
     */
    public int getAge() {
        return age;
    }

    /**
     * Gets the gender.
     *
     * @return the gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * Gets the breed.
     *
     * @return the breed
     */
    public String getBreed() {
        return breed;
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
     * @param fee the new adoption fee
     */
    public void setAdoptionFee(double fee) {
        this.adoptionFee = fee;
    }

    /**
     * Checks if is adopted.
     *
     * @return true, if is adopted
     */
    public boolean isAdopted() {
        return adopted;
    }

    /**
     * Sets the adopted.
     *
     * @param adopted the new adopted
     */
    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    /**
     * Adds the vaccination.
     *
     * @param v the v
     */
    public void addVaccination(Vaccination v) {
        vaccinations.add(v);
    }

    /**
     * Gets the vaccinations.
     *
     * @return the vaccinations
     */
    public ArrayList<Vaccination> getVaccinations() {
        return vaccinations;
    }

    /**
     * Checks if is fully vaccinated.
     *
     * @return true, if is fully vaccinated
     */
    public boolean isFullyVaccinated() {
        boolean vaccinated = !vaccinations.isEmpty();
        for (int i = 0; i < vaccinations.size() && vaccinated; i++) {
            if (vaccinations.get(i).isDue()) {
                vaccinated = false;
            }
        }
        return vaccinated;
    }

    /**
     * Calculate care cost.
     *
     * @return the double
     */
    public abstract double calculateCareCost();

    /**
     * Gets the species.
     *
     * @return the species
     */
    public abstract String getSpecies();

    /**
     * Compare to.
     *
     * @param other the other
     * @return the int
     */
    @Override
    public int compareTo(Pet other) {
        return name.compareToIgnoreCase(other.name);
    }

    /**
     * Equals.
     *
     * @param o the o
     * @return true, if successful
     */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Pet)) {
            return false;
        }
        return petId == ((Pet) o).petId;
    }

    /**
     * Hash code.
     *
     * @return the int
     */
    @Override
    public int hashCode() {
        return petId;
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return "ID= " + petId
                + "\nName= " + name
                + "\nSpecies= " + getSpecies()
                + "\nBreed= " + breed
                + "\nAge= " + age
                + "\nGender= " + gender
                + "\nFee= " + adoptionFee + " TL"
                + "\nAdopted= " + adopted
                + "\nVaccinated= " + isFullyVaccinated();
    }

    /**
     * Gets the total pets.
     *
     * @return the total pets
     */
    public static int getTotalPets() {
        return totalPets;
    }

    /**
     * Sets the total pets.
     *
     * @param amount the new total pets
     */
    public static void setTotalPets(int amount) {
        totalPets = amount;
    }
}
