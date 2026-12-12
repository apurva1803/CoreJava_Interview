package com.rays.io.serialization;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class TestAccountDeserialization {

	public static void main(String[] args) throws Exception {

        ObjectInputStream in = new ObjectInputStream(new FileInputStream("/Users/apurvaraut/Desktop/Image/account.txt"));

        Account s = (Account) in.readObject();
 
        System.out.println("Name: " + s.name);
        System.out.println("Balance: " + s.balance);

        in.close();
       
    }
}
