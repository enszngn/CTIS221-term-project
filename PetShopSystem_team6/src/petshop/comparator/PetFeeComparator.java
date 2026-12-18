package petshop.comparator;

import java.util.Comparator;

import petshop.model.Pet;

// Sorts pets by adoption fee, cheapest first.
public class PetFeeComparator implements Comparator<Pet> {

    // Compares two pets by adoption fee (without the discount).
    // Note: equal values return 0, so those items keep their original order when sorting.
    @Override
    public int compare(Pet p1, Pet p2) {
        return Double.compare(p1.getAdoptionFee(), p2.getAdoptionFee());
    }
}
