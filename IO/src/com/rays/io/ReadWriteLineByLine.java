package com.rays.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadWriteLineByLine {

	public static void main(String[] args) throws IOException {

		BufferedReader reader = new BufferedReader(new FileReader("/Users/apurvaraut/Desktop/Image/Doc.txt"));

		BufferedWriter writer = new BufferedWriter(new FileWriter("/Users/apurvaraut/Desktop/Image/output.txt"));
		String line = reader.readLine();

		while (line != null) {
			System.out.println(line);

			writer.write(line);
			writer.newLine();

			line = reader.readLine();

		}

		reader.close();
		writer.close();
	}

}
