package petshop.model;

// TODO: Auto-generated Javadoc
/**
 * The Class Bird.
 */
public class Bird extends Pet {

    /** The Constant CAGE_COST. */
    private static final double CAGE_COST = 50;

    /** The can fly. */
    private boolean canFly;
    
    /** The can talk. */
    private boolean canTalk;

    /**
     * Instantiates a new bird.
     *
     * @param name the name
     * @param age the age
     * @param gender the gender
     * @param breed the breed
     * @param adoptionFee the adoption fee
     * @param canFly the can fly
     * @param canTalk the can talk
     */
    public Bird(String name, int age, String gender, String breed, double adoptionFee,
                boolean canFly, boolean canTalk) {
        super(name, age, gender, breed, adoptionFee);
        this.canFly = canFly;
        this.canTalk = canTalk;
    }

    /**
     * Checks if is can fly.
     *
     * @return true, if is can fly
     */
    public boolean isCanFly() {
        return canFly;
    }

    /**
     * Checks if is can talk.
     *
     * @return true, if is can talk
     */
    public boolean isCanTalk() {
        return canTalk;
    }

    /**
     * Calculate care cost.
     *
     * @return the double
     */
    @Override
    public double calculateCareCost() {
        double cost = 100 + CAGE_COST;
        if (canTalk) {
            cost += 50;
        }
        return cost;
    }

    /**
     * Gets the species.
     *
     * @return the species
     */
    @Override
    public String getSpecies() {
        return "Bird";
    }

    /**
     * Discount.
     *
     * @return true, if successful
     */
    @Override
    public boolean discount() {
        return getAge() >= 5;
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nCan Fly= " + canFly
                + "\nCan Talk= " + canTalk;
    }
}
