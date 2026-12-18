package petshop.model;

// Bird is-a Pet.
public class Bird extends Pet {

    private static final double CAGE_COST = 50;

    private boolean canFly;
    private boolean canTalk;

    // Creates a bird.
    // The values are not checked here.
    public Bird(String name, int age, String gender, String breed, double adoptionFee,
                boolean canFly, boolean canTalk) {
        super(name, age, gender, breed, adoptionFee);
        this.canFly = canFly;
        this.canTalk = canTalk;
    }

    // Tells whether the bird can fly.
    public boolean isCanFly() {
        return canFly;
    }

    // Tells whether the bird can talk.
    public boolean isCanTalk() {
        return canTalk;
    }

    // Monthly care cost = 100 + 50 cage cost, plus 50 TL if the bird can talk.
    // Note: canFly does not change the cost. The result is always 150 or 200.
    @Override
    public double calculateCareCost() {
        double cost = 100 + CAGE_COST;
        if (canTalk) {
            cost += 50;
        }
        return cost;
    }

    // Returns the species name.
    @Override
    public String getSpecies() {
        return "Bird";
    }

    // Birds that are 5 years or older get a discount.
    // Note: exactly 5 years gets the discount.
    @Override
    public boolean discount() {
        return getAge() >= 5;
    }

    // Returns the pet info plus the bird's own fields.
    @Override
    public String toString() {
        return super.toString() + ", Can Fly= " + canFly + ", Can Talk= " + canTalk;
    }
}
