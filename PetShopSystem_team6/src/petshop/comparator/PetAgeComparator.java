package petshop.comparator;

import java.util.Comparator;

import petshop.model.Pet;

/** Compares pets by age in ascending order. */
public class PetAgeComparator implements Comparator<Pet> {

    @Override
    public int compare(Pet p1, Pet p2) {
        return p1.getAge() - p2.getAge();
    }
}
