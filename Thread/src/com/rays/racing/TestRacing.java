package com.rays.racing;

public class TestRacing {

	public static void main(String[] args) {

		Account acc = new Account();

        Racing t1 = new Racing("Apurva", acc);

        Racing t2 = new Racing("Ameya", acc);

		t1.start();
		t2.start();
	}
	
	//	jab multiple threads same shared data ko ek saath access ya modify karte hain
	//	aur result unke execution timing par depend karta hai, us situation ko race
	//	condition kehte hain.
	
}
