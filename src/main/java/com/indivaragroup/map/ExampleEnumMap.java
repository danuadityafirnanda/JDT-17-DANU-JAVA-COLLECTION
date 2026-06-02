package com.indivaragroup.map;

import com.indivaragroup.others.model.Day;

import java.util.EnumMap;
import java.util.Map;

public class ExampleEnumMap     {
    public static void enumMapFunction(){
        EnumMap<Day, String> jadwal = new EnumMap<>(Day.class);

        //tambah data
        jadwal.put(Day.SENIN, "Meeting");
        jadwal.put(Day.RABU, "Workshop");
        jadwal.put(Day.JUMAT, "Review");

        //print semua tabel
        for (Map.Entry<Day, String> entry : jadwal.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // ambil jadwal hari tertentu
        System.out.println("Jadwal hari rabu : " + jadwal.get(Day.RABU));

        // Cek apakah hari tertentu ada jadwal
        System.out.println("Apakah ada jadwal di hari kamis ? " + jadwal.containsKey(Day.KAMIS));
    }
}
