package petshop.model;

// TODO: Auto-generated Javadoc
/**
 * The Class Dog.
 */
public class Dog extends Pet {

    /** The Constant WALK_COST_PER_MINUTE. */
    private static final double WALK_COST_PER_MINUTE = 5;

    /** The trained. */
    private boolean trained;
    
    /** The daily walk minutes. */
    private int dailyWalkMinutes;

    /**
     * Instantiates a new dog.
     *
     * @param name the name
     * @param age the age
     * @param gender the gender
     * @param breed the breed
     * @param adoptionFee the adoption fee
     * @param trained the trained
     * @param dailyWalkMinutes the daily walk minutes
     */
    public Dog(String name, int age, String gender, String breed, double adoptionFee,
               boolean trained, int dailyWalkMinutes) {
        super(name, age, gender, breed, adoptionFee);
        this.trained = trained;
        this.dailyWalkMinutes = dailyWalkMinutes;
    }

    /**
     * Checks if is trained.
     *
     * @return true, if is trained
     */
    public boolean isTrained() {
        return trained;
    }

    /**
     * Gets the daily walk minutes.
     *
     * @return the daily walk minutes
     */
    public int getDailyWalkMinutes() {
        return dailyWalkMinutes;
    }

    /**
     * Calculate care cost.
     *
     * @return the double
     */
    @Override
    public double calculateCareCost() {
        double cost = 300 + dailyWalkMinutes * WALK_COST_PER_MINUTE;
        if (!trained) {
            cost += 200;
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
        return "Dog";
    }

    /**
     * Discount.
     *
     * @return true, if successful
     */
    @Override
    public boolean discount() {
        return getAge() >= 8;
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nTrained= " + trained
                + "\nWalk= " + dailyWalkMinutes + " min";
    }
}
