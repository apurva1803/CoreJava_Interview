package com.rays.comparator;

import java.util.Comparator;

public class EmployeeShortByIdName implements Comparator<Employee> {

	@Override
	public int compare(Employee e1, Employee e2) {
		if (e1.getId() == e2.getId()) {
			return e1.name.compareTo(e2.getName());
		}
		return e1.getId() - e2.getId();
	}

}
