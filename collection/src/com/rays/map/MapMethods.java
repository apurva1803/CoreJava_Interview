package com.rays.map;

import java.util.HashMap;
import java.util.Map;

public class MapMethods {

	public static void main(String[] args) {

		Map<Integer, String> map = new HashMap<Integer, String>();

		// put()
		map.put(101, "A");
		map.put(102, "B");
		map.put(103, "C");
		map.put(104, "D");
		map.put(105, "E");

		System.out.println("Map = " + map);
		
		System.out.println("--------------------------------");

		// size()
		System.out.println("Size = " + map.size());

		// isEmpty()
		System.out.println("Is Empty = " + map.isEmpty());

		// get()
		System.out.println("Get 103 = " + map.get(103));
		
		System.out.println("--------------------------------");

		// containsKey()
		System.out.println("Contains Key 102 = " + map.containsKey(102));

		// containsValue()
		System.out.println("Contains Value A = " + map.containsValue("A"));
		
		System.out.println("--------------------------------");

		// keySet()
		System.out.println("Keys = " + map.keySet());

		// values()
		System.out.println("Values = " + map.values());
		
		System.out.println("--------------------------------");

		// entrySet()
		System.out.println("Entries = " + map.entrySet());

		// remove()
		map.remove(104);
		System.out.println("After Remove = " + map);
		
		System.out.println("--------------------------------");

		// clear()
		map.clear();
		System.out.println("After Clear = " + map);

		// isEmpty()
		System.out.println("Is Empty = " + map.isEmpty());

	}
}

//Output:
//	Map = {101=A, 102=B, 103=C, 104=D, 105=E}
//	--------------------------------
//	Size = 5
//	Is Empty = false
//	Get 103 = C
//	--------------------------------
//	Contains Key 102 = true
//	Contains Value A = true
//	--------------------------------
//	Keys = [101, 102, 103, 104, 105]
//	Values = [A, B, C, D, E]
//	--------------------------------
//	Entries = [101=A, 102=B, 103=C, 104=D, 105=E]
//	After Remove = {101=A, 102=B, 103=C, 105=E}
//	--------------------------------
//	After Clear = {}
//	Is Empty = true
