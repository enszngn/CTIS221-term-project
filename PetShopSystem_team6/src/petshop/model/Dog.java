package petshop.model;

// Dog is-a Pet.
public class Dog extends Pet {

    private static final double WALK_COST_PER_MINUTE = 5;

    private boolean trained;
    private int dailyWalkMinutes;

    // Creates a dog.
    // The values are not checked here.
    // Note: negative walk minutes are accepted and make the care cost lower.
    public Dog(String name, int age, String gender, String breed, double adoptionFee,
               boolean trained, int dailyWalkMinutes) {
        super(name, age, gender, breed, adoptionFee);
        this.trained = trained;
        this.dailyWalkMinutes = dailyWalkMinutes;
    }

    // Tells whether the dog is trained.
    public boolean isTrained() {
        return trained;
    }

    // Returns the daily walking minutes.
    public int getDailyWalkMinutes() {
        return dailyWalkMinutes;
    }

    // Monthly care cost = 300 + walk minutes * 5, plus 200 TL training if not trained.
    // Note: a trained dog with 0 walk minutes costs the minimum, 300 TL.
    @Override
    public double calculateCareCost() {
        double cost = 300 + dailyWalkMinutes * WALK_COST_PER_MINUTE;
        if (!trained) {
            cost += 200; // training cost
        }
        return cost;
    }

    // Returns the species name.
    @Override
    public String getSpecies() {
        return "Dog";
    }

    // Dogs that are 8 years or older get a discount.
    // Note: exactly 8 years gets the discount, 7 years does not.
    @Override
    public boolean discount() {
        return getAge() >= 8;
    }

    // Returns the pet info plus the dog's own fields.
    @Override
    public String toString() {
        return super.toString() + ", Trained= " + trained + ", Walk= " + dailyWalkMinutes + " min";
    }
}
