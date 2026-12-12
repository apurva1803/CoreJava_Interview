package com.rays.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadWriteLineByLine {

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new FileReader("/Users/apurvaraut/Desktop/Image/Doc.txt"));

		BufferedWriter bw = new BufferedWriter(new FileWriter("/Users/apurvaraut/Desktop/Image/output.txt"));
		
		String line ;

		while ((line = br.readLine()) != null) {
			
			System.out.println(line);

			bw.write(line);
			bw.newLine();

		}

		br.close();
		bw.close();
	}

}
