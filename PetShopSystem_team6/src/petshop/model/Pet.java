package petshop.model;

import java.util.ArrayList;

import petshop.interfaces.Discountable;

public abstract class Pet implements Comparable<Pet>, Discountable {

    private static int totalPets = 0;

    private final int petId;
    private String name;
    private int age;
    private String gender;
    private String breed;
    private double adoptionFee;
    private boolean adopted;
    private ArrayList<Vaccination> vaccinations = new ArrayList<Vaccination>();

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

    public void setAdoptionFee(double fee) {
        this.adoptionFee = fee;
    }

    public boolean isAdopted() {
        return adopted;
    }

    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    public void addVaccination(Vaccination v) {
        vaccinations.add(v);
    }

    public ArrayList<Vaccination> getVaccinations() {
        return vaccinations;
    }

    public boolean isFullyVaccinated() {
        boolean vaccinated = !vaccinations.isEmpty();
        for (int i = 0; i < vaccinations.size() && vaccinated; i++) {
            if (vaccinations.get(i).isDue()) {
                vaccinated = false;
            }
        }
        return vaccinated;
    }

    public abstract double calculateCareCost();

    public abstract String getSpecies();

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
        return "ID= " + petId + ", Name= " + name + ", Species= " + getSpecies() + ", Breed= " + breed
                + ", Age= " + age + ", Gender= " + gender + ", Fee= " + adoptionFee + " TL"
                + ", Adopted= " + adopted + ", Vaccinated= " + isFullyVaccinated();
    }

    public static int getTotalPets() {
        return totalPets;
    }

    public static void setTotalPets(int amount) {
        totalPets = amount;
    }
}
