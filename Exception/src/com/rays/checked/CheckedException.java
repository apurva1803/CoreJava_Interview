package com.rays.checked;

public class CheckedException {

	public static void main(String[] args) throws Exception {
		dad();
	}

	public static void dad() throws Exception {
		mom();
	}

	public static void mom() throws Exception {
		son();
	}

	public static void son() throws Exception {
		throw new Exception();
	}
}

//Output:
//	Exception in thread "main" java.lang.Exception
//	at com.rays.checked.CheckedException.son(CheckedException.java:18)
//	at com.rays.checked.CheckedException.mom(CheckedException.java:14)
//	at com.rays.checked.CheckedException.dad(CheckedException.java:10)
//	at com.rays.checked.CheckedException.main(CheckedException.java:6)
