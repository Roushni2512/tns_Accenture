package com.tnsif.polymorphismprogram;
class Calculator1{
	void sub(int a,int b) {
		System.out.println("sub= " + (a-b));
	}
	void sub(int a,int b,int c) {
		System.out.println("sub = " + (a-b-c));
	}
	void sub(double a,double b) {
		System.out.println("sub = " + (a-b));
	}
}

public class overloadingexample{
	public static void main(String[] args) {
		Calculator1 c = new Calculator1();
		c.sub(100, 200);
		c.sub(25.05, 56.4);
		c.sub(10, 563, 1245);
	}
}