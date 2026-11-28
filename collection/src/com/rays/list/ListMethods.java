package com.rays.list;

import java.util.ArrayList;
import java.util.List;

public class ListMethods {

	public static void main(String[] args) {

		List list = new ArrayList();

		list.add('a');
		list.add('b');
		list.add(null);
		list.add(null);
		list.add('c');

		List list2 = new ArrayList();

		list2.add('d');
		list2.add('e');

		System.out.println("list : " +list);
		System.out.println( "Sublist: "+ list.subList(1, 2));
		
		System.out.println("--------------------------------");
		
		System.out.println(list.get(2));
		System.out.println(list.contains('a'));
		
		System.out.println(list);
		
		System.out.println("--------------------------------");
		
		System.out.println(list.addAll(list2));
		
		System.out.println(list);
		
		System.out.println(list.containsAll(list2));
		
		System.out.println("--------------------------------");
		
		System.out.println("remove: " +list.remove(2));
		System.out.println(list);
		
		System.out.println("--------------------------------");
		
		System.out.println("set: " +list.set(1, 'A'));
		System.out.println(list);

		System.out.println("--------------------------------");
		
		list.clear();

		System.out.println(list.isEmpty());
		System.out.println(list);

	}
}

//Output:
//	list : [a, b, null, null, c]
//	Sublist: [b]
//	--------------------------------
//	null
//	true
//	[a, b, null, null, c]
//	--------------------------------
//	true
//	[a, b, null, null, c, d, e]
//	true
//	--------------------------------
//	remove: null
//	[a, b, null, c, d, e]
//	--------------------------------
//	set: b
//	[a, A, null, c, d, e]
//	--------------------------------
//	true
//	[]
	
