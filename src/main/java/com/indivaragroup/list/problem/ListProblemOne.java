package com.indivaragroup.list.problem;

import java.util.ArrayList;
import java.util.List;

public class ListProblemOne {
    public static void listProblemOneFunction(){
        ArrayList data = new ArrayList<>();
        data.add("Budi");
        data.add("Dani");

        System.out.println("Sebelum method dipanggil : " + data);
        showData(data);
        System.out.println("Sesudah method dipanggil : " + data);
    }

    private static void showData(List data){
        data.add("Data tidak disengaja");
        System.out.println("Di dalam method : " + data );
    }

}
