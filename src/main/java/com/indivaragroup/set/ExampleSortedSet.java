package com.indivaragroup.set;

import java.util.SortedSet;
import java.util.TreeSet;

public class ExampleSortedSet {
    public static void sortedSetFunction(){
        SortedSet<Integer> angka = new TreeSet<>();

        angka.add(5);
        angka.add(2);
        angka.add(8);
        angka.add(1);
        angka.add(9);
        angka.add(3);

        TreeSet<Integer> treeSet = (TreeSet<Integer>) angka;
        System.out.println("Nilai terkecil : " + treeSet.first());
        System.out.println("Nilai terbesar : " + treeSet.last());

        System.out.println("headSet(5) : " + treeSet.headSet(5));
        System.out.println("tailSet(5) : " + treeSet.tailSet(5));
        System.out.println("subSet(3, 8) : " + treeSet.subSet(3, 8));

    }
}
