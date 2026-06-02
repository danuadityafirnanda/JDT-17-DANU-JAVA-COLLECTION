package com.indivaragroup.challenge.employee.service;

//Buat kelas objek isinya 2 pegawai, punya nama, jenis kelamin (chart L/P), alamat dan gaji
// di main class, buat 10 data yang berisi
// setelah itu buat beberapa function, yang pertama sorting berdasarkan nama(asc)
// buat function lagi untuk sorting berdasarkan jenis kelamin, print berapa pria dan berapa wanita, manual
// sorting berdasarkan kotam misal > jakarta berapa, makasar berapa. Tidak perlu ada sorting list
// buat sorting untuk mengurutkan gaji, dari yang terbesar > ke terkecil (dec)


// tambahan buat kodenya sesingkat mungkin dengan memanfaatkan fungsi-fungsi collection
// tambahkan note (ini fungsinya untuk apa)


import com.indivaragroup.challenge.employee.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {
    public static List<Employee> provideData(){
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Danu", 'L', "Jakarta", 10_000_000));
        employees.add(new Employee("Budi", 'L', "Bandung", 8_500_000));
        employees.add(new Employee("Siti", 'P', "Surabaya", 9_200_000));
        employees.add(new Employee("Agus", 'L', "Semarang", 7_800_000));
        employees.add(new Employee("Rina", 'P', "Jakarta", 6_500_000));
        employees.add(new Employee("Joko", 'L', "Bandung", 11_000_000));
        employees.add(new Employee("Ayu", 'P', "Denpasar", 8_000_000));
        employees.add(new Employee("Hendra", 'L', "Makassar", 9_500_000));
        employees.add(new Employee("Maya", 'P', "Palembang", 7_000_000));
        employees.add(new Employee("Reza", 'L', "Balikpapan", 12_500_000));
        employees.add(new Employee("Fitri", 'P', "Semarang", 6_800_000));

        return employees;
    }

    public static void printHeader(String header){
        System.out.printf("\n=================   %-20s=================\n", header);
    }

    public static void run(){
        List<Employee> employeeList = provideData();
        sortByName(employeeList);
        countByGender(employeeList);
        countByAddress(employeeList);
        sortBySalary(employeeList);
    }

    // a-z
    public static void sortByName(List<Employee> employeeList){
        printHeader("Sorting by name");

        for (int i = 0; i < employeeList.size() - 1; i++) {
            for (int j = 0; j < employeeList.size() - 1 - i; j++) {
                Employee emp1 = employeeList.get(j);
                Employee emp2 = employeeList.get(j + 1);

                if (emp1.getName().compareToIgnoreCase(emp2.getName()) > 0) {
                    employeeList.set(j, emp2);
                    employeeList.set(j + 1, emp1);
                }
            }
        }

        for (Employee emp : employeeList) {
            emp.print();
        }
    }

    public static void countByGender(List<Employee> employeeList){
        printHeader("Count by gender");
        int countL = 0;
        int countP = 0;

        for (int i = 0; i < employeeList.size(); i++) {
            if (employeeList.get(i).getGender() == 'L') {
                countL++;
            } else {
                countP++;
            }
        }

        System.out.printf(
                "Total karyawan laki-laki : %d\n" +
                "Total karyawan perempuan : %d\n",
                countL, countP
        );

    }

    public static void countByAddress(List<Employee> employeeList){
        printHeader("Count by address");
        List<String> addressList = new ArrayList<>();

        for (int i = 0; i < employeeList.size(); i++) {
            if (!addressList.contains(employeeList.get(i).getAddress())) {
                addressList.add(employeeList.get(i).getAddress());
                int count = 0;
                for (Employee emp : employeeList) {
                    if (emp.getAddress().equalsIgnoreCase(employeeList.get(i).getAddress())) {
                        count++;
                    };
                }
                System.out.printf("%-15s : %d\n",  employeeList.get(i).getAddress(), count);
            }
        }
    }

    public static void sortBySalary(List<Employee> employeeList){
        printHeader("Sorting by salary");

        for (int i = 0; i < employeeList.size() - 1; i++) {
            for (int j = 0; j < employeeList.size() - 1 - i; j++) {
                Employee emp1 = employeeList.get(j);
                Employee emp2 = employeeList.get(j + 1);

                if (emp1.getSalary() < emp2.getSalary()) {
                    employeeList.set(j, emp2);
                    employeeList.set(j + 1, emp1);
                }
            }
        }

        for (Employee emp : employeeList) {
            emp.print();
        }
    }


}
