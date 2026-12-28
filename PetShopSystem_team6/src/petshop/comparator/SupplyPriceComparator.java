package petshop.comparator;

import java.util.Comparator;

import petshop.model.Supply;

public class SupplyPriceComparator implements Comparator<Supply> {

    @Override
    public int compare(Supply s1, Supply s2) {
        return Double.compare(s1.getPrice(), s2.getPrice());
    }
}
