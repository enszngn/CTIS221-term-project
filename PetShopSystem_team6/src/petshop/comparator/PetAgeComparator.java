package petshop.comparator;

import java.util.Comparator;

import petshop.model.Pet;

// TODO: Auto-generated Javadoc
/**
 * The Class PetAgeComparator.
 */
public class PetAgeComparator implements Comparator<Pet> {

    /**
     * Compare.
     *
     * @param p1 the p 1
     * @param p2 the p 2
     * @return the int
     */
    @Override
    public int compare(Pet p1, Pet p2) {
        return p1.getAge() - p2.getAge();
    }
}
