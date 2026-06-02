package com.indivaragroup.set.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class ExampleStackDeque {
    public static void stackDequeFunction(){
        Deque stack = new ArrayDeque();

        // Push data seperti menumpuk buku
        stack.push("Buku 1");
        stack.push("Buku 2");
        stack.push("Buku 3");

        System.out.println("Tumpukan : " + stack);

        while (!stack.isEmpty()){
            System.out.println("Keluar : " + stack.pop());
        }
    }
}
