package com.rays.custom;

public class TestLoginException {

	public static void main(String[] args) {
		String r = "admi";

		try {
			if (r.equals("admin")) {
				System.out.println("Bhai Valid User Hee");
			} else {
				throw new LoginException();
			}
		} catch (LoginException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
}

//Output:
//	Valid User Nahi Hee Bhai tu
//	com.rays.custom.LoginException: Valid User Nahi Hee Bhai tu
//		at com.rays.custom.TestLoginException.main(TestLoginException.java:12)
