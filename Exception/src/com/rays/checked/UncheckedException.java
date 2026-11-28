package com.rays.checked;

public class UncheckedException {

	public static void main(String[] args) {
		dad();
	}

	public static void dad() {
		mom();
	}

	public static void mom() {
		son();
	}

	public static void son() {
		throw new RuntimeException();
	}
}

//Output:
//	Exception in thread "main" java.lang.RuntimeException
//	at com.rays.checked.UncheckedException.son(UncheckedException.java:18)
//	at com.rays.checked.UncheckedException.mom(UncheckedException.java:14)
//	at com.rays.checked.UncheckedException.dad(UncheckedException.java:10)
//	at com.rays.checked.UncheckedException.main(UncheckedException.java:6)
