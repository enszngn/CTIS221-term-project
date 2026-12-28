package petshop.model;

public class Cat extends Pet {

    private static final double GROOMING_COST = 150;

    private double hairLength;
    private boolean neutered;

    public Cat(String name, int age, String gender, String breed, double adoptionFee,
               double hairLength, boolean neutered) {
        super(name, age, gender, breed, adoptionFee);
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
        return getAge() >= 10;
    }

    @Override
    public String toString() {
        return super.toString() + ", Hair= " + hairLength + " cm, Neutered= " + neutered;
    }
}
