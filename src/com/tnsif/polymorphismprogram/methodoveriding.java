package com.tnsif.polymorphismprogram;
class payment{
	void pay() {
		System.out.println("processing payment");
	}
}
class creditcard extends payment{
	@Override
	void pay() {
		System.out.println("payment done from credit card");
	}
}

public class methodoveriding {
	public static void main(String[] args) {
		creditcard c =new creditcard();
		c.pay();
		
	}
	

}
