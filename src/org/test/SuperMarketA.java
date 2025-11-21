package org.test;

public class SuperMarketA {
	public void productOne() {
		System.out.println("100");
	}

	public void productTwo() {
		System.out.println("150");
	}

	public void productThree() {
		System.out.println("180");
	}

	public static void main(String[] args) {
		SuperMarketA obj1 = new SuperMarketA();
		obj1.productOne();
		obj1.productTwo();
		obj1.productThree();

	}

}
