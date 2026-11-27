package com.rays.exception;

public class TestNumberFormateException {

	public static void main(String[] args) {

		String str = "Apurva123";

		try {
			System.out.println(Integer.parseInt(str));
		} catch (NumberFormatException e) {
			//System.out.println(e.getMessage());
			//e.printStackTrace();
			System.out.println(e);
		}
	}
}

//Output:
//	java.lang.NumberFormatException: For input string: "Apurva123"
