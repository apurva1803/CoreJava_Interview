package com.rays.io.serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestAccount{

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
		
		Account a = new Account("Apurva", 10000);

		System.out.println("Before Serilization = " + a);

		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("/Users/apurvaraut/Desktop/Image/account.txt"));

		out.writeObject(a);

		out.close();

		ObjectInputStream in = new ObjectInputStream(new FileInputStream("/Users/apurvaraut/Desktop/Image/account.txt"));

		System.out.println(in.readObject());

		in.close();

	}

}

//Output:
//	Before Serilization = Apurva 10000
//	Apurva 10000
