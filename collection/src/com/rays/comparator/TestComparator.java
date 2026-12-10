package com.rays.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestComparator {

	public static void main(String[] args) {

		List list = new ArrayList();

		list.add(new Employee(101, "D", 5000));
		list.add(new Employee(101, "B", 3300));
		list.add(new Employee(202, "C", 4000));
		list.add(new Employee(402, "A", 5000));
		
		
		EmployeeSortByIdName byIdName = new EmployeeSortByIdName();
		  
		Collections.sort(list, byIdName);
		  
		 for (Object o : list) { 
			 System.out.println(o); 
		}
		 
		 
		 System.out.println("----------------");
		 
		 
		
		 EmployeeSortByName byName = new EmployeeSortByName();
		  
		 Collections.sort(list, byName);
		  
		 for (Object o : list) { 
			 System.out.println(o); 
		}
		 
		 
		System.out.println("----------------");
		 

		EmployeeSortByIdNameSalary id = new EmployeeSortByIdNameSalary();

		Collections.sort(list, id);

		for (Object o : list) {
			System.out.println(o);
		}
		
		 

	}
}

//Output:
//	101 B 3300
//	101 D 5000
//	202 C 4000
//	402 A 5000
//	----------------
//	402 A 5000
//	101 B 3300
//	202 C 4000
//	101 D 5000
//	----------------
//	101 B 3300
//	101 D 5000
//	202 C 4000
//	402 A 5000
