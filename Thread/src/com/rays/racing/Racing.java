package com.rays.racing;

public class Racing extends Thread {

	String name = null;

	Account acc ;
	
	public Racing(String name, Account acc) {
        this.name = name;
        this.acc = acc;
    }

	@Override
	public void run() {
		for (int i = 1; i <= 3; i++) {
			acc.deposit(name, 1000);
		}
	}

}
