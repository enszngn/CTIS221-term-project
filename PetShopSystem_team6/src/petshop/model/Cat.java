package petshop.model;

// TODO: Auto-generated Javadoc
/**
 * The Class Cat.
 */
public class Cat extends Pet {

    /** The Constant GROOMING_COST. */
    private static final double GROOMING_COST = 150;

    /** The hair length. */
    private double hairLength;
    
    /** The neutered. */
    private boolean neutered;

    /**
     * Instantiates a new cat.
     *
     * @param name the name
     * @param age the age
     * @param gender the gender
     * @param breed the breed
     * @param adoptionFee the adoption fee
     * @param hairLength the hair length
     * @param neutered the neutered
     */
    public Cat(String name, int age, String gender, String breed, double adoptionFee,
               double hairLength, boolean neutered) {
        super(name, age, gender, breed, adoptionFee);
        this.hairLength = hairLength;
        this.neutered = neutered;
    }

    /**
     * Gets the hair length.
     *
     * @return the hair length
     */
    public double getHairLength() {
        return hairLength;
    }

    /**
     * Checks if is neutered.
     *
     * @return true, if is neutered
     */
    public boolean isNeutered() {
        return neutered;
    }

    /**
     * Calculate care cost.
     *
     * @return the double
     */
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

    /**
     * Gets the species.
     *
     * @return the species
     */
    @Override
    public String getSpecies() {
        return "Cat";
    }

    /**
     * Discount.
     *
     * @return true, if successful
     */
    @Override
    public boolean discount() {
        return getAge() >= 10;
    }

    /**
     * To string.
     *
     * @return the string
     */
    @Override
    public String toString() {
        return super.toString()
                + "\nHair= " + hairLength + " cm"
                + "\nNeutered= " + neutered;
    }
}
