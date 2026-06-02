package com.indivaragroup.set.queue;

import java.util.Collections;
import java.util.PriorityQueue;

public class ExamplePriorityQueue {
    public static void priorityQueueFunction(){
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(5);
        pq.offer(1);
        pq.offer(8);
        pq.offer(3);
        pq.offer(9);
        pq.offer(2);

        System.out.println("Priority queue (Urutan Internal) : " + pq);

        System.out.println("Keluar dari priority queue (Terkecil Dulu) : ");

        while (!pq.isEmpty()){
            System.out.println(pq.poll() + " ");
        }

        System.out.println();

        PriorityQueue<Integer> pqTerbalik = new PriorityQueue<>(Collections.reverseOrder());

        pqTerbalik.offer(5);
        pqTerbalik.offer(1);
        pqTerbalik.offer(8);
        pqTerbalik.offer(3);
        pqTerbalik.offer(9);
        pqTerbalik.offer(2);

        System.out.println("Priority queue (Urutan Internal) : " + pqTerbalik);
        System.out.println("Kelaur dair priority queue reverse (Terbesar dulu ) : ");
        while (!pqTerbalik.isEmpty()){
            System.out.println(pqTerbalik.poll() + " ");
        }
    }
}
