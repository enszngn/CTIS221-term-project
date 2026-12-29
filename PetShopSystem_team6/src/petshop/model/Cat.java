package petshop.model;

/** Represents a cat and its grooming, care-cost and discount rules. */
public class Cat extends Pet {

    private static final double GROOMING_COST = 150;

    private double hairLength;

    private boolean neutered;

    public Cat(int petId, String name, int age, String gender, String breed, double adoptionFee,
               double hairLength, boolean neutered) {
        super(petId, name, age, gender, breed, adoptionFee);
        this.hairLength = hairLength;
        this.neutered = neutered;
    }

    public double getHairLength() {
        return hairLength;
    }

    public boolean isNeutered() {
        return neutered;
    }

    @Override
    public double calculateCareCost() {
        double cost = 250;
        if (hairLength > 5) {
            cost += GROOMING_COST;
        }
        if (!neutered) {
            cost += 100;
        }
        return cost;
    }

    @Override
    public String getSpecies() {
        return "Cat";
    }

    @Override
    public boolean discount() {
        return age >= 10;
    }

    @Override
    public String toString() {
    	String status;

    	if (neutered)
    	    status = "Yes";
    	else
    	    status = "No";

    	return super.toString() + "\nHair length: " + hairLength
    	        + " cm | Neutered: " + status;
    }
}
