package com.indivaragroup.list.immutable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImmutableListTwo {
    public static void immutableListTwoFunction(){
        // cara 1: list kosong immutable
        List list1 = Collections.emptyList();

        //Cara 2 : list dengan 1 element
        List list2 = Collections.singletonList("Apel");

        //Cara 3 : cara modern java 9
        List list3 = List.of("Apel", "Mangga", "Jeruk");

        //Cara 4 : Konversi dari list yang ada
        List exisitingList = new ArrayList();
        exisitingList.add("Pisang");
        exisitingList.add("Semangka");
        List list4 = Collections.unmodifiableList(exisitingList);

        // Print semua hasilnya

    }
}
