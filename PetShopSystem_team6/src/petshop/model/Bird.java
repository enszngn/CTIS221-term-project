package petshop.model;

public class Bird extends Pet {

    private static final double CAGE_COST = 50;

    private boolean canFly;
    private boolean canTalk;

    public Bird(String name, int age, String gender, String breed, double adoptionFee,
                boolean canFly, boolean canTalk) {
        super(name, age, gender, breed, adoptionFee);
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
        return getAge() >= 5;
    }

    @Override
    public String toString() {
        return super.toString() + ", Can Fly= " + canFly + ", Can Talk= " + canTalk;
    }
}
