package com.indivaragroup.set;

import java.util.HashSet;

public class ExampleHashSet {
    public static void hasSetFunction(){
        HashSet<String> buah = new HashSet<>();

        buah.add("Apel");
        buah.add("Jeruk");
        buah.add("Pisang");
        buah.add("Apel");

        System.out.println("Isi HashSet : " + buah);
        System.out.println("Mengandung Jeruk ? " + buah.contains("Jeruk"));
        System.out.println("Jumlah data unik : " + buah.size());
    }

}
