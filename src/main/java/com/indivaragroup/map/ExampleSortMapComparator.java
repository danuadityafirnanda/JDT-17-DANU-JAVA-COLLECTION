package com.indivaragroup.map;

import java.util.Comparator;
import java.util.TreeMap;

public class ExampleSortMapComparator {
    public static void sortMapComparator(){
        TreeMap<String, Integer> nilaiMahasiswaZtoA = new TreeMap<>(Comparator.reverseOrder());

        nilaiMahasiswaZtoA.put("Citra", 88);
        nilaiMahasiswaZtoA.put("Andi", 75);
        nilaiMahasiswaZtoA.put("Budi", 92);
        nilaiMahasiswaZtoA.put("Dewi", 85);
        System.out.println("TreeMap Urutan Z-A : " + nilaiMahasiswaZtoA);

        TreeMap<String, Integer> nilaiMahasiswaBerdasarkanPanjang = new TreeMap<>(Comparator.comparing(String::length));
        nilaiMahasiswaBerdasarkanPanjang.put("Citra", 88);
        nilaiMahasiswaBerdasarkanPanjang.put("Andi", 75);
        nilaiMahasiswaBerdasarkanPanjang.put("Budi", 92);
        nilaiMahasiswaBerdasarkanPanjang.put("Dewi", 85);
        System.out.println("TreeMap berdasarkan panjang key : " + nilaiMahasiswaBerdasarkanPanjang);
    }
}
