package com.indivaragroup.challenge.employeclean.service;

//Buat kelas objek isinya 2 pegawai, punya nama, jenis kelamin (chart L/P), alamat dan gaji
// di main class, buat 10 data yang berisi
// setelah itu buat beberapa function, yang pertama sorting berdasarkan nama(asc)
// buat function lagi untuk sorting berdasarkan jenis kelamin, print berapa pria dan berapa wanita, manual
// sorting berdasarkan kotam misal > jakarta berapa, makasar berapa. Tidak perlu ada sorting list
// buat sorting untuk mengurutkan gaji, dari yang terbesar > ke terkecil (dec)

// tambahan buat kodenya sesingkat mungkin dengan memanfaatkan fungsi-fungsi collection
// tambahkan note (ini fungsinya untuk apa)

import com.indivaragroup.challenge.employeclean.data.EmployeeDataProvider;
import com.indivaragroup.challenge.employeclean.model.EmployeeClean;
import com.indivaragroup.challenge.employeclean.util.EmployeeFormatter;

import java.util.*;

public class EmployeeServiceClean {

    public void run(){
        List<EmployeeClean> employeeCleanList = new EmployeeDataProvider().get();
        sortByName(employeeCleanList);
        countByGender(employeeCleanList);
        countByAddress(employeeCleanList);
        sortBySalary(employeeCleanList);
    }


    private void sortByName(List<EmployeeClean> employeeCleanList){
        EmployeeFormatter.printHeader("Sorting by name");

        // Sorting employeeList berdasarkan nama A-Z menggunakan comparator
        employeeCleanList.sort(Comparator.comparing(EmployeeClean::getName));

        // Iterasi element Employee dan panggil fungsi print() pakai forEach dan method reference
        employeeCleanList.forEach(EmployeeClean::print);
    }

    private void countByGender(List<EmployeeClean> employeeCleanList){
        EmployeeFormatter.printHeader("Count by gender");

        // map buat nampung char gender (key) sama count (value)
        Map<Character, Integer> genderCount = new LinkedHashMap<>();

        // kalau gender belum ada, set jadi 1
        // kalau sudah ada, jumlahkan nilai lama dengan 1 pake method reference Integer::sum
        employeeCleanList.forEach(employeeClean -> genderCount.merge(employeeClean.getGender(), 1, Integer::sum));

        // print pake forEach lambda map genderCount
        genderCount.forEach((gender, count) ->
                System.out.printf("Jumlah Karyawan %s : %d\n",  gender == 'P' ? "Laki-laki" : "Perempuan", count));
    }

    private void countByAddress(List<EmployeeClean> employeeCleanList){
        EmployeeFormatter.printHeader("Count by address");

        // map buat nampung String address (key) sama count (value)
        Map<String, Integer> addressCount =  new HashMap<>();

        // kalau address belum ada, set jadi 1
        // kalau sudah ada, jumlahkan nilai lama dengan 1 pake method reference Integer::sum
        employeeCleanList.forEach(employeeClean -> addressCount.merge(employeeClean.getAddress(), 1, Integer::sum));

        // print pake forEach lambda map addressCount
        addressCount.forEach((address, count)-> System.out.printf("%-15s : %d\n",  address, count));
    }

    private void sortBySalary(List<EmployeeClean> employeeCleanList){
        EmployeeFormatter.printHeader("Sorting by salary");

        // Sorting employeeList berdasarkan gaji (dec) pakai comparator
        employeeCleanList.sort(Comparator.comparing(EmployeeClean::getSalary).reversed());

        // Itarasi element Employee dan panggil fungsi print() pakai forEach dan method reference
        employeeCleanList.forEach(EmployeeClean::print);
    }


}
