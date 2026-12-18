package petshop.comparator;

import java.util.Comparator;

import petshop.model.Supply;

// Sorts supplies by price, cheapest first.
public class SupplyPriceComparator implements Comparator<Supply> {

    // Compares two supplies by unit price (without the discount).
    // Note: equal values return 0, so those items keep their original order when sorting.
    @Override
    public int compare(Supply s1, Supply s2) {
        return Double.compare(s1.getPrice(), s2.getPrice());
    }
}
