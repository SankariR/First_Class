package org.test;

public class PolyCompile {
	public void methodOverload(int a) {
		System.out.println(a);
	}

	public void methodOverload(int a, int b) {
		System.out.println(a +" "+ b);
	}

	public void methodOverload(String c) {
		System.out.println(c);
	}

	public static void main(String[] args) {
		PolyCompile obj1 = new PolyCompile();
		obj1.methodOverload(12);
		obj1.methodOverload(12, 15);
		obj1.methodOverload("Hello");

	}

}
