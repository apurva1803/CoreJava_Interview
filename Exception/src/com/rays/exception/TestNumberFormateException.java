package com.rays.exception;

public class TestNumberFormateException {

	public static void main(String[] args) {

		String str = "Apurva123";

		try {
			System.out.println(Integer.parseInt(str));
		} catch (NumberFormatException e) {
			//System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
}
