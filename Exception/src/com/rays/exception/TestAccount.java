package com.rays.exception;

public class TestAccount {

	public static void main(String[] args) {

		Account a = new Account();

		a.setBalance(1000);
		a.deposite(500);
		
		try {
			a.withdrawl(2000);

		} catch (InsuficientBalance e) {
			System.out.println(e);
		}
	}
}
