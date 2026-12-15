package com.rays.thread;

public class ByRunabble implements Runnable {

	String name = null;

	public ByRunabble(String name) {
		this.name = name;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 3; i++) {
			
			System.out.println(i + " = " + name);
			
		}

	}
	
	public static void main(String[] args) {

		Thread t1 = new Thread(new ByRunabble("Apurva"));
		Thread t2 = new Thread(new ByRunabble("Deshmukh"));

		t1.start();
		t2.start();
	}
	
}