package com.rays.streamAPI;

import java.util.Arrays;

public class EvenOddWithStream {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		
		System.out.println("======Even======");

		Arrays.stream(arr).filter(e -> e % 2 == 0).forEach(System.out::println);

		System.out.println("======Odd======");

		Arrays.stream(arr).filter(e -> e % 2 != 0).forEach(System.out::println);

	}

}

//Output:
//	======Even======
//	2
//	4
//	6
//	8
//	10
//	======Odd======
//	1
//	3
//	5
//	7
//	9

