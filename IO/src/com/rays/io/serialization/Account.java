package com.rays.io.serialization;

import java.io.Serializable;

public class Account implements Serializable {

	String name;
	public transient int balance;

	public Account(String name, int balance) {
		this.name = name;
		this.balance = balance;

	}

	@Override
	public String toString() {
		return name + " " + balance;
	}

}
