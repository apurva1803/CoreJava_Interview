package com.rays.racing;

public class Account {

	private int balance = 0;

	public void setBalance(int balance) {

		this.balance = balance;
	}

	public int getBalance() {
		return balance;

	}

	public void deposit(String name, int amount) {

		// int total = getBalance() + amount;
		// setBalance(total);
		// System.out.println(name + " " + getBalance());

		synchronized (this) {
			int total = getBalance() + amount;
			setBalance(total);
			System.out.println(name + " " + getBalance());
		}
	}
}
