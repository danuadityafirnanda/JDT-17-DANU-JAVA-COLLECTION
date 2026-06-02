package com.indivaragroup.challenge.employee.model;

//Buat kelas objek isinya 2 pegawai, punya nama, jenis kelamin (chart L/P), alamat dan gaji
// di main class, buat 10 data yang berisi
// setelah itu buat beberapa function, yang pertama sorting berdasarkan nama(asc)
// buat function lagi untuk sorting berdasarkan jenis kelamin, print berapa pria dan berapa wanita, manual
// sorting berdasarkan kota
// buat sorting untuk mengurutkan gaji, dari yang terbesar > ke terkecil (dec)


import java.text.NumberFormat;
import java.util.Locale;

public class Employee {
    private String name;
    private char gender;
    private String address;
    private double salary;

    public Employee(String name, char gender, String address, double salary) {
        this.name = name;
        this.gender = gender;
        this.address = address;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    public String getAddress() {
        return address;
    }

    public double getSalary() {
        return salary;
    }

    public void print(){
        System.out.printf(
                "%-10s | %-1s | %-14s | %s\n",
                this.name, this.gender, this.address, rupiahFormatter(this.salary)
        );
    }

    private static String rupiahFormatter(double value){
        Locale locale = new Locale("in", "ID");
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(locale);

        return rupiah.format(value).replace(",00", "");
    }
}
