package com.indivaragroup.set;

import java.util.NavigableSet;
import java.util.TreeSet;

public class ExampleNavigableSet {
    public static void navigableSetFunction(){
        NavigableSet<Integer> set = new TreeSet<>();

        set.add(1);
        set.add(3);
        set.add(5);
        set.add(7);
        set.add(9);
        set.add(11);

        System.out.println("Isi navigableSet : " + set);
        System.out.println("lower(6) : " + set.lower(6)); // lebih kecil dari 6
        System.out.println("floor(6) : " + set.floor(6)); // lebih kecil atau sama dengan 6
        System.out.println("higher(6) : " + set.higher(6)); // lebih besar dari 6
        System.out.println("ceiling(6) : " + set.ceiling(6)); // lebih besar atau sama dengan 6
        System.out.println("ceiling(5) : " + set.ceiling(5)); // sama dengan 5
        System.out.println("Urutan Terbalik : " + set.descendingSet());
    }
}
