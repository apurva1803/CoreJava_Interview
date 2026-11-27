package com.rays.trycatch;

public class TryWithoutCatch {

	public static void main(String[] args) {

		try {
			System.out.println("Hello");
		} finally {
			System.out.println("Finally");
		}
	}

}

//Output:
//	Hello
//	Finally
