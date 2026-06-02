package com.indivaragroup.set.queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class ExampleQueue {
    public static void queueFunciton(){
        Queue antrian = new ArrayDeque();

        antrian.offer("Pelanggan A");
        antrian.offer("Pelanggan B");
        antrian.offer("Pelanggan C");

        System.out.println("Antrian : " + antrian);
        System.out.println("Paling depan : " + antrian.peek());

        while (!antrian.isEmpty()){
            System.out.println("Melayani : " + antrian.poll());
        }
    }
}
