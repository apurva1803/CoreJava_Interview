package com.rays.thread;

public class JoinThread extends Thread {

	String name = null;

	public JoinThread(String name) {
		this.name = name;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 3; i++) {
			System.out.println(i + " = " + name);
		}
	}

	public static void main(String[] args) {

		JoinThread t1 = new JoinThread("Ram");
		JoinThread t2 = new JoinThread("Shyam");

		t1.start();

		try {
			
			t1.join();
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		t2.start();

	}

}
