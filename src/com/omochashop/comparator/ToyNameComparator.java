package com.omochashop.comparator;

import com.omochashop.model.Toy;
import java.util.Comparator;

/**
 * Comparator that sorts toys alphabetically by name.
 */
public class ToyNameComparator implements Comparator<Toy> {
    @Override
    public int compare(Toy t1, Toy t2) {
        int cmp = t1.getName().compareToIgnoreCase(t2.getName());
        if (cmp == 0) {
            return t1.getToyId().compareToIgnoreCase(t2.getToyId());
        }
        return cmp;
    }
}
