package petshop.model;

// Cat is-a Pet.
public class Cat extends Pet {

    private static final double GROOMING_COST = 150;

    private double hairLength;
    private boolean neutered;

    // Creates a cat.
    // The values are not checked here.
    public Cat(String name, int age, String gender, String breed, double adoptionFee,
               double hairLength, boolean neutered) {
        super(name, age, gender, breed, adoptionFee);
        this.hairLength = hairLength;
        this.neutered = neutered;
    }

    // Returns the hair length in cm.
    public double getHairLength() {
        return hairLength;
    }

    // Tells whether the cat is neutered.
    public boolean isNeutered() {
        return neutered;
    }

    // Monthly care cost = 250, plus 150 TL grooming if the hair is longer than 5 cm,
    // plus 100 TL if the cat is not neutered.
    // Note: hair of exactly 5 cm does NOT need grooming.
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

    // Returns the species name.
    @Override
    public String getSpecies() {
        return "Cat";
    }

    // Cats that are 10 years or older get a discount.
    // Note: exactly 10 years gets the discount.
    @Override
    public boolean discount() {
        return getAge() >= 10;
    }

    // Returns the pet info plus the cat's own fields.
    @Override
    public String toString() {
        return super.toString() + ", Hair= " + hairLength + " cm, Neutered= " + neutered;
    }
}
