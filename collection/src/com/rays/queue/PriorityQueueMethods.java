package com.rays.queue;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueMethods {

	public static void main(String[] args) {

        Queue<Integer> q = new PriorityQueue<>();

        q.add(10);
        q.add(20);
        q.add(30);

        System.out.println(q);

        Integer e = q.element();
        System.out.println("Element: " + e);

        e = q.remove();
        System.out.println("Remove: " + e);

        System.out.println("-----------");
        
        Iterator<Integer> it = q.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}

//Output:
//	[10, 20, 30]
//	Element: 10
//	Remove: 10
//	-----------
//	20
//	30
