package com.indivaragroup.map;

import java.util.HashMap;
import java.util.Map;

public class ExampleHashMap {
    public static void hashMapFunction(){
        HashMap<String, Integer> nilaiMahasiswa = new HashMap<>();

        // tambah data
        nilaiMahasiswa.put("Budi", 85);
        nilaiMahasiswa.put("Siti", 92);
        nilaiMahasiswa.put("Andi", 78);

        // print semua data
        System.out.println("Semua nilai mahasiswa");
        System.out.println(nilaiMahasiswa);

        // Ambil nilai siti
        System.out.println("Nilai siti : " + nilaiMahasiswa.get("Siti"));

        //update nilai budi
        nilaiMahasiswa.put("Budi", 90);

        //cek apakah "Andi" ada
        System.out.println("Apakah andi ada ? " + nilaiMahasiswa.containsKey("Andi"));

        //Hapus "Andi"
        nilaiMahasiswa.remove("Andi");

        //Loop semua data menggunakan entry set
        for (Map.Entry<String, Integer> entry : nilaiMahasiswa.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

    }
}
