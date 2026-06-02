package com.indivaragroup.challenge.employeclean.util;

import java.text.NumberFormat;
import java.util.Locale;

public class EmployeeFormatter {
    public static String rupiahFormat(double value){
        Locale locale = new Locale("in", "ID");
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(locale);

        return rupiah.format(value).replace(",00", "");
    }

    public static void printHeader(String header){
        System.out.printf("\n=================   %-20s=================\n", header);
    }
}
