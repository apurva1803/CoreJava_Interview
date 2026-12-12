package com.rays.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReadLineByLine {

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		String line ;
		
		System.out.println("Enter lines (type exit to stop):");

		while ((line = br.readLine()) != null) {
			
			if (line.equalsIgnoreCase("exit")) {
                break;
            }
			
			System.out.println(line);
			
		}
		br.close();

	}
}
