package com.rays.io;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadCharByChar {

	public static void main(String[] args) throws IOException {

		FileReader file = new FileReader("/Users/apurvaraut/Desktop/Image/Doc.txt");

		FileWriter wfile = new FileWriter("/Users/apurvaraut/Desktop/Image/Copy.txt");

		int ch = file.read();

		while (ch != -1) {

			System.out.println((char) ch);

			wfile.write(ch);

			ch = file.read();
		}

		wfile.close();
		file.close();

		System.out.println("File copied successfully.");
	}
}
