package com.indivaragroup.set.comparator;

import com.indivaragroup.others.model.Person;

import java.util.TreeSet;

public class ExampleComparatorSet {
    public static void comparatorSetFunction(){
        TreeSet<Person> people = new TreeSet<>(new PersonComparator());

        people.add(new Person("Budi", 25));
        people.add(new Person("Andi", 30));
        people.add(new Person("Citra", 22));

        people.forEach(p -> System.out.println(p.getName()));
    }
}
