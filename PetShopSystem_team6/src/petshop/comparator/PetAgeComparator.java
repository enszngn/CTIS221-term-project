package petshop.comparator;

import java.util.Comparator;

import petshop.model.Pet;

// Sorts pets by age, youngest first.
public class PetAgeComparator implements Comparator<Pet> {

    // Compares two pets by age.
    // Note: equal values return 0, so those items keep their original order when sorting.
    @Override
    public int compare(Pet p1, Pet p2) {
        return p1.getAge() - p2.getAge();
    }
}
