package com.rays.io;

import java.util.Scanner;

public class ReadFromConsole {

public static void main(String[] args) {
		
		String lName = "Deshmukh";

		Scanner sc = new Scanner(System.in);

		
		System.out.println("Enter Your Name:");
		String name = sc.nextLine();
		System.out.println(name +" "+ lName);
		
	}
}
