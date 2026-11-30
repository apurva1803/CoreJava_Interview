package com.rays.collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionMethods {

	public static void main(String[] args) {
		
		Collection c = new ArrayList();

		c.add(10);
		c.add(20);
		c.add(30);
		c.add(40);

		System.out.println(c);
		
		System.out.println("add: " +c.add(50));
		System.out.println("addAll: " + c.addAll(c));
		
		System.out.println(c);
		
		System.out.println("--------------------------------");
		
		System.out.println("size: " + c.size());
		System.out.println("contains: " +c.contains(10));
		
		System.out.println(c);
		
		Collection c1 = new ArrayList();
		
		c1.add(10);
		c1.add(20);
		
		c.retainAll(c1);
		System.out.println("After retainAll : " + c);
		
		System.out.println("--------------------------------");
		
		System.out.println("contains all: " + c.containsAll(c));
		System.out.println(c.isEmpty());
		System.out.println("Remove 10: "+ c.remove(10));
		
		
		System.out.println("--------------------------------");
		
		System.out.println(c);
		
		System.out.println("removeall: " +c.removeAll(c));
		
		c.clear();
		System.out.println(c);
	}
}


//Output:
//	[10, 20, 30, 40]
//	add: true
//	addAll: true
//	[10, 20, 30, 40, 50, 10, 20, 30, 40, 50]
//	--------------------------------
//	size: 10
//	contains: true
//	[10, 20, 30, 40, 50, 10, 20, 30, 40, 50]
//	After retainAll : [10, 20, 10, 20]
//	--------------------------------
//	contains all: true
//	false
//	Remove 10: true
//	--------------------------------
//	[20, 10, 20]
//	removeall: true
//	[]


	
