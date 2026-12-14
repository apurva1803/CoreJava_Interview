package com.rays.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class TestSplitFile2Line {

	public static void main(String[] args) throws Exception {

		File file = new File("/Users/apurvaraut/Desktop/Image/Doc.txt");

		BufferedReader br = new BufferedReader(new FileReader(file));

		int fileNo = 1;

		String line = br.readLine();

		while (line != null) {

			System.out.println("Create file" + fileNo);
			
			BufferedWriter bw = new BufferedWriter(new FileWriter("/Users/apurvaraut/Desktop/Image/Split" + fileNo + ".txt"));

			for (int i = 1; i <= 2; i++) {

				if (line == null) {
					break;
				}

				System.out.println(line);
				
				bw.write(line);
				bw.newLine();

				line = br.readLine();

			}
			
			
			fileNo++;
			
			

			bw.close();	
			

		}

		br.close();

	}
}
