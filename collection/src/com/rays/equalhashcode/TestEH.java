package com.rays.equalhashcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TestEH {

	public static void main(String[] args) {

		Employee e1 = new Employee(1, "abc", 100);

		Employee e2 = new Employee(1, "xyz", 100);
		
		Employee e3 = new Employee(1, "abc", 100);
		
		System.out.println(e1.equals(e2));
		System.out.println(e1.equals(e3));
		
		System.out.println();
		
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());
		System.out.println(e3.hashCode());

		// ArrayList uses equals() for searching and removing objects.
		System.out.println("---------List---------");
		
		List list = new ArrayList();
		
		list.add(e1);
		list.add(e2);
		
		System.out.println("list: " + list);

		System.out.println("list: " + list.remove(e3));
		
		System.out.println("list: " + list);
		
		
		//HashSet first uses hashCode() to find the bucket and then uses equals() to check equality
		System.out.println("---------Set---------");
		
		Set s = new HashSet();

		s.add(e1);
		s.add(e2);
		s.add(e3);
		
		System.out.println(s);
		
		System.out.println(s.size());
		
		
		System.out.println("---------Map---------");
		
		Map m = new HashMap();
		
		m.put(e1, "Employee1");
		m.put(e2, "Employee2");
		m.put(e3, "Employee3");
		
		System.out.println(m);
		System.out.println(m.size());
		
	}

}

//ArrayList → Uses equals().
//
//HashSet → Uses hashCode() first, then equals() when needed.
//
//HashMap → Uses hashCode() first, then equals() when needed.

//Output:
//	in equals
//	false
//	in equals
//	true
//
//	in hascode
//	-886429248
//	in hascode
//	-206032599
//	in hascode
//	-886429248
//	---------List---------
//	list: [1 abc 100, 1 xyz 100]
//	in equals
//	list: true
//	list: [1 xyz 100]
//	---------Set---------
//	in hascode
//	in hascode
//	in hascode
//	in equals
//	[1 xyz 100, 1 abc 100]
//	2
//	---------Map---------
//	in hascode
//	in hascode
//	in hascode
//	in equals
//	{1 xyz 100=Employee2, 1 abc 100=Employee3}
//	2
//
