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
		
		
		EmployeeShortByIdName byIdName = new EmployeeShortByIdName();
		  
		Collections.sort(list, byIdName);
		  
		 for (Object o : list) { 
			 System.out.println(o); 
		}
		 
		 
		 System.out.println("----------------");
		 
		 
		
		 EmployeeShortByName byName = new EmployeeShortByName();
		  
		 Collections.sort(list, byName);
		  
		 for (Object o : list) { 
			 System.out.println(o); 
		}
		 
		 
		System.out.println("----------------");
		 

		EmployeeShortByIdNameSalary id = new EmployeeShortByIdNameSalary();

		Collections.sort(list, id);

		for (Object o : list) {
			System.out.println(o);
		}
		
		 

	}
}
