package com.omochashop.comparator;

import com.omochashop.model.Toy;
import java.util.Comparator;

/**
 * Comparator that sorts toys by their discounted selling price.
 */
public class ToyPriceComparator implements Comparator<Toy> {
    private final boolean ascending;

    public ToyPriceComparator() {
        this(true);
    }

    public ToyPriceComparator(boolean ascending) {
        this.ascending = ascending;
    }

    @Override
    public int compare(Toy t1, Toy t2) {
        int cmp = Double.compare(t1.calculateDiscountedPrice(), t2.calculateDiscountedPrice());
        if (cmp == 0) {
            cmp = t1.getName().compareToIgnoreCase(t2.getName());
        }
        return ascending ? cmp : -cmp;
    }
}
