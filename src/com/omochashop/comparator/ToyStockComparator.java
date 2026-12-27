package com.omochashop.comparator;

import com.omochashop.model.Toy;
import java.util.Comparator;

/**
 * Comparator that sorts toys by remaining stock count (descending by default).
 */
public class ToyStockComparator implements Comparator<Toy> {
    private final boolean descending;

    public ToyStockComparator() {
        this(true);
    }

    public ToyStockComparator(boolean descending) {
        this.descending = descending;
    }

    @Override
    public int compare(Toy t1, Toy t2) {
        int cmp = Integer.compare(t1.getStockCount(), t2.getStockCount());
        if (cmp == 0) {
            cmp = t1.getName().compareToIgnoreCase(t2.getName());
        }
        return descending ? -cmp : cmp;
    }
}
