package com.rays.map;

import java.util.HashMap;

public class MapIterator {

	
	public static void main(String[] args) {

		HashMap m = new HashMap();

		m.put(1, "one");
		m.put(2, "two");
		m.put(3, "three");
		m.put(4000, "fourth");
		m.put(4, null);

		for (Object o : m.entrySet()) {

			System.out.println(o);

		}

		
		System.out.println(m);
		
		System.out.println("-----------------------");

		for (Object o : m.values()) {

			System.out.println(o);

			// System.out.println(m);
		}

		System.out.println("-----------------------");
		
		for (Object o : m.keySet()) {

			System.out.println(o);
		}

	}
}

//Output:
//	4000=fourth
//	1=one
//	2=two
//	3=three
//	4=null
//	-----------------------
//	{4000=fourth, 1=one, 2=two, 3=three, 4=null}
//	fourth
//	one
//	two
//	three
//	null
//	-----------------------
//	4000
//	1
//	2
//	3
//	4

	
