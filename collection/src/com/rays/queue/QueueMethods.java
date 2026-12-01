package com.rays.queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueMethods {

	public static void main(String[] args) {
		
		Queue<String> q = new ArrayBlockingQueue<>(3);
		
		q.add("A");
		q.add("B");
		q.add("C");
		
		System.out.println(q.offer("D"));
		
		System.out.println(q);
		System.out.println("Peek: " + q.peek());
		System.out.println("Poll: " + q.poll());
		System.out.println(q);
		System.out.println("Remove: " + q.remove() );
		System.out.println(q);
		System.out.println("Element: " + q.element());
		
		System.out.println(q.offer("D"));
	}

}
//peek() → Queue ka pehla element dekhta hai, lekin remove nahi karta.
//poll() → Queue ka pehla element return karke remove kar deta hai.
//remove() → Queue ka pehla element remove karta hai, aur agar queue empty ho to Exception deta hai.
//element() → Queue ka pehla element return karta hai, lekin remove nahi karta; agar queue empty ho to Exception deta hai.

//Output:
// 	false
//	[A, B, C]
//	Peek: A
//	Poll: A
//	[B, C]
//	Remove: B
//	[C]
//	Element: C
