package com.indivaragroup.set;


import com.indivaragroup.others.model.Day;

import java.util.EnumSet;

public class ExampleEnumSet {
    public static void enumSetFunction(){
        EnumSet<Day> hariKerja = EnumSet.of(
                Day.SENIN, Day.SELASA, Day.RABU, Day.KAMIS, Day.JUMAT
        );

        EnumSet<Day> akhirPekan = EnumSet.of(
                Day.SABTU, Day.MINGGU
        );

        EnumSet<Day> semuaHari = EnumSet.allOf(
                Day.class
        );

        System.out.println("Hari Kerja : " + hariKerja);
        System.out.println("Hari Libur : " + akhirPekan);
        System.out.println("Semua Hari : " + semuaHari);
    }
}
