package petshop.model;

/** Represents a bird, its abilities, monthly care cost and discount rule. */
public class Bird extends Pet {

    private static final double CAGE_COST = 50;

    private boolean canFly;

    private boolean canTalk;

    public Bird(int petId, String name, int age, String gender, String breed, double adoptionFee,
                boolean canFly, boolean canTalk) {
        super(petId, name, age, gender, breed, adoptionFee);
        this.canFly = canFly;
        this.canTalk = canTalk;
    }

    public boolean isCanFly() {
        return canFly;
    }

    public boolean isCanTalk() {
        return canTalk;
    }

    @Override
    public double calculateCareCost() {
        double cost = 100 + CAGE_COST;
        if (canTalk) {
            cost += 50;
        }
        return cost;
    }

    @Override
    public String getSpecies() {
        return "Bird";
    }

    @Override
    public boolean discount() {
        return age >= 5;
    }

    @Override
    public String toString() {
    	String flyStatus, talkStatus;

    	if (canFly)
    	    flyStatus = "Yes";
    	else
    	    flyStatus = "No";

    	if (canTalk)
    	    talkStatus = "Yes";
    	else
    	    talkStatus = "No";

    	return super.toString() + "\nCan fly: " + flyStatus
    	        + " | Can talk: " + talkStatus;
    }
}
