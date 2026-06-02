package com.indivaragroup.map;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class ExampleIdentityHashMap {
    public static void identityHasMapFunction(){
        String key1 = new String("Kunci");
        String key2 = new String("Kunci");

        Map<String, String> hashMap = new HashMap<>();
        hashMap.put(key1, "nilai 1");
        hashMap.put(key2, "nilai 2");

        Map<String, String> identityHashMap = new IdentityHashMap<>();
        identityHashMap.put(key1, "nilai 1");
        identityHashMap.put(key2, "nilai 2");

        System.out.println("HashMap size : " + hashMap.size());
        System.out.println("IdentityHashMap size : " + identityHashMap.size());
    }
}
