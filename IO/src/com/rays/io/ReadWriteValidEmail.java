package com.rays.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadWriteValidEmail {

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new FileReader("/Users/apurvaraut/Desktop/Image/email.txt"));

		BufferedWriter bw = new BufferedWriter(new FileWriter("/Users/apurvaraut/Desktop/Image/CopyEmail.txt"));

		String email;

		while ((email = br.readLine()) != null) {
			
			if (email.matches("^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$")) {
				
				System.out.println(email);

				bw.write(email);
				bw.newLine();
			}
		}
		
		br.close();
		bw.close();

		System.out.println("Email valid check successfully");
	}
}
