package com.tnsif.polymorphismprogram;
class Calculator{
	void add(int a,int b) {
		System.out.println("sum = " + (a+b));
	}
	void add(int a,int b,int c) {
		System.out.println("sum = " + (a+b+c));
	}
	void add(double a,double b) {
		System.out.println("sum = " + (a+b));
	}
}

public class methodoverloading{
	public static void main(String[] args) {
		Calculator c=new Calculator();
		c.add(100, 200);
		c.add(25.05, 56.4);
		c.add(10, 563, 1245);
	}
}