package com.rays.io.serialization;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestEmployeeEx {

	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {

		Employee e = new Employee(1, "Apurva");

		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("/Users/apurvaraut/Desktop/Image/employee.txt"));

		out.writeObject(e);

		out.close();

		System.out.println("Object Serializable Successfully");

		ObjectInputStream in = new ObjectInputStream(new FileInputStream("/Users/apurvaraut/Desktop/Image/employee.txt"));

		System.out.println(in.readObject());

		in.close();

	}

}

//Output:
//	Object Serializable Successfully
//	1 = Apurva
