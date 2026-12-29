package petshop.model;

/** Represents a dog and its training, walking, care-cost and discount rules. */
public class Dog extends Pet {

    private static final double WALK_COST_PER_MINUTE = 5;

    private boolean trained;

    private int dailyWalkMinutes;

    public Dog(int petId, String name, int age, String gender, String breed, double adoptionFee,
               boolean trained, int dailyWalkMinutes) {
        super(petId, name, age, gender, breed, adoptionFee);
        this.trained = trained;
        this.dailyWalkMinutes = dailyWalkMinutes;
    }

    public boolean isTrained() {
        return trained;
    }

    public int getDailyWalkMinutes() {
        return dailyWalkMinutes;
    }

    @Override
    public double calculateCareCost() {
        double cost = 300 + dailyWalkMinutes * WALK_COST_PER_MINUTE;
        if (!trained) {
            cost += 200;
        }
        return cost;
    }

    @Override
    public String getSpecies() {
        return "Dog";
    }

    @Override
    public boolean discount() {
        return age >= 8;
    }

    @Override
    public String toString() {
    	String status;

    	if (trained)
    	    status = "Yes";
    	else
    	    status = "No";

    	return super.toString() + "\nTrained: " + status
    	        + " | Daily walk: " + dailyWalkMinutes + " min";
    }
}
