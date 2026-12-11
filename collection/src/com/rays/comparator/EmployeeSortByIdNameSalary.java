package com.rays.comparator;

import java.util.Comparator;

public class EmployeeSortByIdNameSalary implements Comparator<Employee>{

	@Override
	public int compare(Employee e1, Employee e2)  {

		if (e1.getId() == e2.getId() || e1.getName().equals(e2.getName())) {
			return e1.getSalary() - e2.getSalary();

		} else if (e1.getSalary() == e2.getSalary()) {
			
			return e1.getName().compareTo(e2.getName());
			
		}
		return e1.getId() - e2.getId();

	}
}
