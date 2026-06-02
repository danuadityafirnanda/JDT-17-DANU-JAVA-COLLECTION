package com.indivaragroup.challenge.employeclean.data;

import com.indivaragroup.challenge.employeclean.model.EmployeeClean;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDataProvider {
    public List<EmployeeClean> get(){
        List<EmployeeClean> employeeCleans = new ArrayList<>();
        employeeCleans.add(new EmployeeClean("Danu", 'L', "Jakarta", 10_000_000));
        employeeCleans.add(new EmployeeClean("Budi", 'L', "Bandung", 8_500_000));
        employeeCleans.add(new EmployeeClean("Siti", 'P', "Surabaya", 9_200_000));
        employeeCleans.add(new EmployeeClean("Agus", 'L', "Semarang", 7_800_000));
        employeeCleans.add(new EmployeeClean("Rina", 'P', "Jakarta", 6_500_000));
        employeeCleans.add(new EmployeeClean("Joko", 'L', "Bandung", 11_000_000));
        employeeCleans.add(new EmployeeClean("Ayu", 'P', "Denpasar", 8_000_000));
        employeeCleans.add(new EmployeeClean("Hendra", 'L', "Makassar", 9_500_000));
        employeeCleans.add(new EmployeeClean("Maya", 'P', "Palembang", 7_000_000));
        employeeCleans.add(new EmployeeClean("Reza", 'L', "Balikpapan", 12_500_000));
        employeeCleans.add(new EmployeeClean("Fitri", 'P', "Semarang", 6_800_000));

        return employeeCleans;
    }
}
