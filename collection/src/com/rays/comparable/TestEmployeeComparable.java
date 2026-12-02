package com.rays.comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmployeeComparable {

	public static void main(String[] args) {

		List<Employee> list = new ArrayList<>();

		list.add(new Employee(1, "Shivam", 120000));
		list.add(new Employee(5, "Apurva", 140000));
		list.add(new Employee(2, "Shivansh", 120000));
		list.add(new Employee(3, "Ameya", 110000));
		list.add(new Employee(4, "Prakash", 140000));

		Collections.sort(list);
		// Collections.shuffle(list);

		System.out.print(list);
	}
}

//Output:
//	[3 110000 Ameya, 5 140000 Apurva, 4 140000 Prakash, 1 120000 Shivam, 2 120000 Shivansh]