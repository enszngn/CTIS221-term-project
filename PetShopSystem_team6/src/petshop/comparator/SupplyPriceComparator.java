package petshop.comparator;

import java.util.Comparator;

import petshop.model.Supply;

// TODO: Auto-generated Javadoc
/**
 * The Class SupplyPriceComparator.
 */
public class SupplyPriceComparator implements Comparator<Supply> {

    /**
     * Compare.
     *
     * @param s1 the s 1
     * @param s2 the s 2
     * @return the int
     */
    @Override
    public int compare(Supply s1, Supply s2) {
        return Double.compare(s1.getPrice(), s2.getPrice());
    }
}
