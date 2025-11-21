package org.test;

public class SuperMarketB extends SuperMarketA {

	@Override
	public void productOne() {
		System.out.println("400");
	}

	@Override
	public void productTwo() {
		System.out.println("500");
	}

	@Override
	public void productThree() {
		System.out.println("600");
	}

	public static void main(String[] args) {
		SuperMarketB obj2 = new SuperMarketB();
		obj2.productOne();
		obj2.productTwo();
		obj2.productThree();

	}

}
