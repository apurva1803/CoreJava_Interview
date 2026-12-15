package com.rays.thread;

public class TestDaemonThread {

	public static void main(String[] args) { 

		DaemonThread t1 = new DaemonThread("Daemon Thread");

		t1.setDaemon(true);
		t1.start();

		for (int i = 1; i <= 5; i++) {

			try {
				
				Thread.sleep(100);
				
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			System.out.println(i + " main Thread");
		}
	}
}

//Output:
//	1 main Thread
//	Daemon Thread
//	2 main Thread
//	3 main Thread
//	Daemon Thread
//	4 main Thread
//	5 main Thread
