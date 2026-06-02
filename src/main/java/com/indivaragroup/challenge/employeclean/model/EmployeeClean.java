package com.indivaragroup.challenge.employeclean.model;

//Buat kelas objek isinya 2 pegawai, punya nama, jenis kelamin (chart L/P), alamat dan gaji
// di main class, buat 10 data yang berisi
// setelah itu buat beberapa function, yang pertama sorting berdasarkan nama(asc)
// buat function lagi untuk sorting berdasarkan jenis kelamin, print berapa pria dan berapa wanita, manual
// sorting berdasarkan kota
// buat sorting untuk mengurutkan gaji, dari yang terbesar > ke terkecil (dec)


import com.indivaragroup.challenge.employeclean.util.EmployeeFormatter;

public class EmployeeClean {
    private String name;
    private char gender;
    private String address;
    private double salary;

    public EmployeeClean(String name, char gender, String address, double salary) {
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
                "%-7s | %-1s | %-14s | %s\n",
                this.name, this.gender, this.address, EmployeeFormatter.rupiahFormat(this.salary)
        );
    }
}
