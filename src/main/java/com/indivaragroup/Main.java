package com.indivaragroup;

import com.indivaragroup.challenge.employeclean.service.EmployeeServiceClean;
import com.indivaragroup.challenge.employee.service.EmployeeService;
import com.indivaragroup.challenge.film.service.FilmService;
import com.indivaragroup.iterator.ExampleCollectionAdd;
import com.indivaragroup.iterator.ExampleCollectionCheck;
import com.indivaragroup.iterator.ExampleCollectionRemove;
import com.indivaragroup.iterator.ExampleIterator;
import com.indivaragroup.list.ExampleList;
import com.indivaragroup.list.immutable.ImmutableList;
import com.indivaragroup.list.immutable.ImmutableListTwo;
import com.indivaragroup.list.problem.ListProblemOne;
import com.indivaragroup.list.problem.ListProblemTwo;
import com.indivaragroup.map.*;
import com.indivaragroup.list.*;
import com.indivaragroup.map.immutable.ExampleImmutableMap;
import com.indivaragroup.set.*;
import com.indivaragroup.set.comparator.ExampleComparatorSet;
import com.indivaragroup.set.immutable.ExampleImmutableSet;
import com.indivaragroup.set.queue.ExamplePriorityQueue;
import com.indivaragroup.set.queue.ExampleQueue;
import com.indivaragroup.set.queue.ExampleStackDeque;

public class Main {

    public static void runFilm() {
        FilmService filmService = new FilmService();
        filmService.run();
    }

    public static void runEmployeeClean(){
        EmployeeServiceClean employeeServiceClean = new EmployeeServiceClean();
        employeeServiceClean.run();
    }

    public static void runEmployees(){
        EmployeeService employeeService = new EmployeeService();
        employeeService.run();
    }

    public static void day1Collection(){
//        Iterator
        ExampleIterator.getExampleIterator();

//         ExampleCollection
        ExampleCollectionAdd.getCollectionToAdd();

//        ExampleCollectionRemove
        ExampleCollectionRemove.getCollectionToRemove();

//        check
        ExampleCollectionCheck.getCollectionToCheck();

//        Example List
        ExampleList.getExampleList();

//        Challenge
        runFilm();
    }

    public static void day2Collection(){
//        ListProblemOne.listProblemOneFunction();
//        ListProblemTwo.listProblemTwoFunction();
//        ImmutableList.immutableListFunction();
//        ImmutableListTwo.immutableListTwoFunction();
//
//        ExampleHashSet.hasSetFunction();
//        ExampleLinkedHashSet.lingkedHashSetFunction();
//        ExampleEnumSet.enumSetFunction();
//        ExampleImmutableSet.immutableSetFunction();
//        ExampleComparatorSet.comparatorSetFunction();
//        ExampleSortedSet.sortedSetFunction();
//        ExampleNavigableSet.navigableSetFunction();
//        ExampleQueue.queueFunciton();
//        ExamplePriorityQueue.priorityQueueFunction();
//        ExampleStackDeque.stackDequeFunction();
//
//        ExampleHashMap.hashMapFunction();
//        ExampleWeakHashMap.weakHashMapFunction();
//        ExampleIdentityHashMap.identityHasMapFunction();
//        ExampleLinkedHashSet.lingkedHashSetFunction();
//        ExampleEnumMap.enumMapFunction();
//        ExampleImmutableMap.immutableMapFunction();
//        ExampleSortedMap.sortedMapFunction();
//        ExampleSortMapComparator.sortMapComparator();
//        ExampleNavigationMap.navigationMapFunction();
//        ExampleEntryMap.entryMapFunction();

//        runEmployees();
        runEmployeeClean();
    }


    public static void main(String[] args) {
//        day1Collection();
        day2Collection();
    }
}