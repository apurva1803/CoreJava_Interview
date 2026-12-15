package com.rays.thread;

public class ByThread extends Thread {

	String name = null;

	public ByThread(String name) {
		this.name = name;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 3; i++) {

			System.out.println(i + " = " + name);
		}
	}
	
	public static void main(String[] args) {

		ByThread t1 = new ByThread("Apurva");
		ByThread t2 = new ByThread("Deshmukh");

		t1.start();
		t2.start();
	}


}
