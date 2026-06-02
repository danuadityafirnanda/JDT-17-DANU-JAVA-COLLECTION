package com.indivaragroup.map;

import java.util.HashMap;
import java.util.Map;

public class ExampleEntryMap {
    public static void entryMapFunction(){
        Map<String, Integer> nilaiMahasiswa = new HashMap<>();
        nilaiMahasiswa.put("Budi", 85);
        nilaiMahasiswa.put("Siti", 92);
        nilaiMahasiswa.put("Andi", 78);
        nilaiMahasiswa.put("Dewi", 88);

        // Cara 1: Iterasi menggunakan entrySet() dan for-each
        for (Map.Entry<String, Integer> entry : nilaiMahasiswa.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // Cara 2: Iterasi menggunakan forEach() dengan lambda (Java 8+)
        nilaiMahasiswa.forEach((nama, nilai) ->
                System.out.println(nama + " = " + nilai)
        );

        // Cara 3: Iterasi hanya key dengan keySet()
        for (String nama : nilaiMahasiswa.keySet()) {
            System.out.println(nama + " = " + nilaiMahasiswa.get(nama));
        }

        // Cara 4: Iterasi hanya value dengan values()
        for (Integer nilai : nilaiMahasiswa.values()) {
            System.out.println(nilai);
        }

    }
}
