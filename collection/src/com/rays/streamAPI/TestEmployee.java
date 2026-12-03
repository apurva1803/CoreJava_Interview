package com.rays.streamAPI;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestEmployee {

	public static void main(String[] args) {

		List<Employee> list = new ArrayList<>();

		list.add(new Employee("A", 50000));
		list.add(new Employee("B", 70000));
		list.add(new Employee("C", 60000));
		list.add(new Employee("D", 20000));
		list.add(new Employee("E", 80000));
		list.add(new Employee("E", 80000));

		// firstHighest
		System.out.println("----------FirstHighest---------");
		list.stream().map(e -> e.getSalary()).distinct().sorted(Comparator.reverseOrder()).limit(1)
				.forEach(System.out::println);

		System.out.println("----------SecondHighest---------");
		list.stream().map(e -> e.getSalary()).distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1)
				.forEach(System.out::println);

		System.out.println("-----Salary greator than 20000------");

		list.stream().filter(e -> e.getSalary() > 20000).forEach(e -> System.out.println(e.getSalary()));

		System.out.println("-----------AccendingOreder----------");
		
		// ascending order
		list.stream().map(e -> e.getSalary()).distinct().sorted().forEach(System.out::println);
		System.out.println("-------------firstLowest-----------");
		list.stream().map(e -> e.getSalary()).distinct().sorted().limit(1).forEach(System.out::println);
		System.out.println("------------SecondLowest---------");
		list.stream().map(e -> e.getSalary()).distinct().sorted().skip(1).limit(1).forEach(System.out::println);

	}

}
//
//| `stream()` | Collection ko Stream me convert karta hai. |
//| `map()` | Har object ko kisi aur value me convert karta hai. |
//| `distinct()` | Duplicate elements remove karta hai. |
//| `sorted()` | Elements ko ascending order me sort karta hai. |
//| `sorted(Comparator.reverseOrder())` | Elements ko descending order me sort karta hai. |
//| `filter()` | Condition ke according elements select karta hai. |
//| `skip(n)` | Shuru ke `n` elements ko skip karta hai. |
//| `limit(n)` | Sirf pehle `n` elements leta hai. |
//| `forEach()` | Har element par action perform karta hai. |
//| `Comparator.reverseOrder()` | Reverse (descending) sorting ke liye comparator deta hai. |

//Ouput:
	
//	----------FirstHighest---------
//	80000
//	----------SecondHighest---------
//	70000
//	-----Salary greator than 20000------
//	50000
//	70000
//	60000
//	80000
//	80000
//	-----------AccendingOreder----------
//	20000
//	50000
//	60000
//	70000
//	80000
//	-------------firstLowest-----------
//	20000
//	------------SecondLowest---------
//	50000
