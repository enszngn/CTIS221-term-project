package petshop.model;

import java.util.ArrayList;

import petshop.interfaces.Discountable;

// Abstract superclass of Dog, Cat and Bird.
// Every pet gets a unique ID from the static counter totalPets.
public abstract class Pet implements Comparable<Pet>, Discountable {

    private static int totalPets = 0;

    private final int petId;
    private String name;
    private int age;
    private String gender;
    private String breed;
    private double adoptionFee;
    private boolean adopted;
    private ArrayList<Vaccination> vaccinations = new ArrayList<Vaccination>(); // has-a

    // Creates a pet. The ID is the next value of totalPets. A new pet is not adopted.
    // The data is NOT checked here; PetShopSystem.addPet checks it.
    // Note: the ID is used even if addPet later rejects the pet,
    // so there can be gaps in the IDs (1, 2, 4 ...).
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

    // Returns the unique ID of the pet.
    public int getPetId() {
        return petId;
    }

    // Returns the name.
    public String getName() {
        return name;
    }

    // Returns the age in years.
    public int getAge() {
        return age;
    }

    // Returns the gender.
    public String getGender() {
        return gender;
    }

    // Returns the breed.
    public String getBreed() {
        return breed;
    }

    // Returns the adoption fee without the discount.
    public double getAdoptionFee() {
        return adoptionFee;
    }

    // Changes the adoption fee.
    // Note: a negative value is not checked here. Old adoptions keep their fee.
    public void setAdoptionFee(double fee) {
        this.adoptionFee = fee;
    }

    // Tells whether the pet is adopted.
    public boolean isAdopted() {
        return adopted;
    }

    // Marks the pet as adopted or not adopted. Normally only adoptPet calls it.
    // Note: setting it back to false does not delete the adoption record.
    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    // Adds a vaccination record to the pet.
    // Note: the same vaccine can be added more than once. The dates are not checked here
    // (the GUI checks the format before calling this).
    public void addVaccination(Vaccination v) {
        vaccinations.add(v);
    }

    // Returns the vaccination list of the pet.
    // Note: this is the real list, not a copy, so changing it changes the pet.
    public ArrayList<Vaccination> getVaccinations() {
        return vaccinations;
    }

    // Checks if the pet has at least one vaccination and none of them is due.
    // Note: a pet with no vaccinations is NOT fully vaccinated.
    // A vaccine due today counts as due.
    public boolean isFullyVaccinated() {
        boolean vaccinated = !vaccinations.isEmpty();
        for (int i = 0; i < vaccinations.size() && vaccinated; i++) {
            if (vaccinations.get(i).isDue()) {
                vaccinated = false;
            }
        }
        return vaccinated;
    }

    // Calculates the monthly care cost. Each subclass calculates it differently.
    public abstract double calculateCareCost();

    // Returns the species name.
    public abstract String getSpecies();

    // Compares two pets by name, ignoring case. Used for the default sorting.
    // Note: two different pets with the same name return 0, although
    // equals() says they are different (equals uses the ID).
    @Override
    public int compareTo(Pet other) {
        return name.compareToIgnoreCase(other.name);
    }

    // Two pets are equal if their IDs are equal.
    // Returns false for null or for an object that is not a Pet.
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Pet)) {
            return false;
        }
        return petId == ((Pet) o).petId;
    }

    // Returns the hash code. It uses the ID, like equals().
    @Override
    public int hashCode() {
        return petId;
    }

    // Returns the pet's information as one line of text.
    @Override
    public String toString() {
        return "ID= " + petId + ", Name= " + name + ", Species= " + getSpecies() + ", Breed= " + breed
                + ", Age= " + age + ", Gender= " + gender + ", Fee= " + adoptionFee + " TL"
                + ", Adopted= " + adopted + ", Vaccinated= " + isFullyVaccinated();
    }

    // Returns how many pets were created so far (including rejected and removed ones).
    public static int getTotalPets() {
        return totalPets;
    }

    // Changes the pet counter. The next pet gets amount + 1 as its ID.
    // Note: setting a smaller value can create pets with the same ID as old pets.
    public static void setTotalPets(int amount) {
        totalPets = amount;
    }
}
