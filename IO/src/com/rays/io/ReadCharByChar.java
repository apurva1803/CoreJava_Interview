package com.rays.io;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadCharByChar {

	public static void main(String[] args) throws IOException {

		FileReader fr = new FileReader("/Users/apurvaraut/Desktop/Image/Doc.txt");

		FileWriter fw = new FileWriter("/Users/apurvaraut/Desktop/Image/Copy.txt");

		int ch;

		while ((ch = fr.read()) != -1) {

			System.out.println((char) ch);

			fw.write(ch);
			
		}

		fw.close();
		fr.close();

		System.out.println("File copied successfully.");
	}
}
