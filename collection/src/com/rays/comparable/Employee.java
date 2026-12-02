package com.rays.comparable;

public class Employee implements Comparable<Employee> {

	private int id;
	private String name;
	private int salary;

	public Employee(int id, String name, int salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public int compareTo(Employee e) {
		if (this.name.equals(e.name)) {
			return 0;
		} else if (this.name.compareTo(e.name) < 0) {
			return -1;
		}
		return 1;
	}

	@Override
	public String toString() {
		return id + " " + salary + " " + name;
	}

}
