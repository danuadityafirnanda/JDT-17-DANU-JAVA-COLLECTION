package com.indivaragroup.map;

import java.util.SortedMap;
import java.util.TreeMap;

public class ExampleSortedMap {
    public static void sortedMapFunction(){
        TreeMap nilaiMahasiswa = new TreeMap<>();


        // add random data nilaiMahasiswa
        nilaiMahasiswa.put("Citra", 88);
        nilaiMahasiswa.put("Andi", 75);
        nilaiMahasiswa.put("Buid", 92);
        nilaiMahasiswa.put("Dewi", 85);

        System.out.println("Isi tree map : " + nilaiMahasiswa);

        System.out.println("Key pertama  : " + nilaiMahasiswa.firstKey());
        System.out.println("Key terakhri : " + nilaiMahasiswa.lastEntry());

        SortedMap<String, Integer> dataSebelumC =  nilaiMahasiswa.headMap("C");
        System.out.println("HeadMap(c) :  " + dataSebelumC);

        SortedMap<String, Integer> dataMulaiC = nilaiMahasiswa.tailMap("C");
        System.out.println("tailMap(c) :  " + dataMulaiC);

    }
}
