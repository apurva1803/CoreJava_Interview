package com.rays.streamAPI;

import java.util.stream.Stream;

public class StreamToArray {

public static void main(String[] args) {
		
		Stream<String> str = Stream.of("Apurva", "Ameya", "Shivansh");
		
		String[] s = str.toArray(e -> new String[e]);
		
		for (int i = 0; i < s.length; i++) {
			
			System.out.println(s[i]);
		}
	}
}

//Output:
//	Apurva
//	Ameya
//	Shivansh

