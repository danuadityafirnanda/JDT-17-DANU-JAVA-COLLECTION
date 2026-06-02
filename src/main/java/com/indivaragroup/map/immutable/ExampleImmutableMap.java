package com.indivaragroup.map.immutable;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ExampleImmutableMap {
    public static void immutableMapFunction(){
        //map kosong
        Map mapKosong = Collections.emptyMap();
        //map satu
        Map satuData = Collections.singletonMap("k1", "v1");
        //map modern
        Map modernMap = Map.of("k1", "v1", "k2", "v2",  "k3", "v3");

        Map existingMap = new HashMap();
        existingMap.put("nama", "Budi");
        existingMap.put("kota", "Jakarta");
        Map immutableDariExisting = Collections.unmodifiableMap(existingMap);
        System.out.println("mapKosong : " + mapKosong);
        System.out.println("satuData : " + satuData);
        System.out.println("modernMap : " + modernMap);
        System.out.println("immutableDariExisting : " + immutableDariExisting);

        //coba tambah
        try {
            mapKosong.put("x", "y");
        } catch (UnsupportedOperationException e) {
            System.out.println("mapKosong tidak bisa diubah : " + e);
        }

        try{
            satuData.put("x", "y");
        } catch (UnsupportedOperationException e) {
            System.out.println("satuData tidak bisa diubah : " + e);
        }

        try {
            modernMap.put("x", "y");
        }  catch (UnsupportedOperationException e) {
            System.out.println("modernMap tidak bisa diubah : " + e);
        }

        try{
            immutableDariExisting.put("x", "y");
        } catch (UnsupportedOperationException e) {
            System.out.println("immutableDariExisting tidak bisa diubah : " + e);
        }
    }
}

