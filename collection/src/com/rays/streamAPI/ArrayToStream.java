package com.rays.streamAPI;

import java.util.Arrays;
import java.util.stream.Stream;

public class ArrayToStream {

	public static void main(String[] args) {

		String[] s = { "abc", "aba" };
		
		Stream str = Arrays.stream(s);
		
		str.sorted().forEach(System.out::println);
	}

}

//Output:
//	aba
//	abc