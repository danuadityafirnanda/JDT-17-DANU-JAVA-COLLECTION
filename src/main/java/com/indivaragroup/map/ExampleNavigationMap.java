package com.indivaragroup.map;

import java.util.NavigableMap;
import java.util.TreeMap;

public class ExampleNavigationMap {
    public static void navigationMapFunction(){
            NavigableMap<Integer, String> map = new TreeMap<>();

            map.put(1, "Satu");
            map.put(3, "Tiga");
            map.put(5, "Lima");
            map.put(7, "Tujuh");
            map.put(9, "Sembilan");

            System.out.println("Isi NavigableMap: " + map);

            System.out.println("lowerKey(6) = " + map.lowerKey(6));
            System.out.println("floorKey(6) = " + map.floorKey(6));
            System.out.println("higherKey(6) = " + map.higherKey(6));
            System.out.println("ceilingKey(6) = " + map.ceilingKey(6));

            System.out.println("descendingMap() = " + map.descendingMap());
        }

}
