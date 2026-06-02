package com.indivaragroup.list.problem;

import java.util.ArrayList;
import java.util.List;

public class ListProblemTwo {
    public static List getData(){
        List data = new ArrayList<>();
        data.add("Apel");
        data.add("Mangga");
        data.add("Jeruk");
        return data;
    }

    public static void listProblemTwoFunction(){
        List data = getData();

        System.out.println("Data awal : " + data);

        // List ini bisa dubah, padahal seharusnya read-only
        data.add("Pisang");

        System.out.println("Setelah diubah" + data);
    }
}
