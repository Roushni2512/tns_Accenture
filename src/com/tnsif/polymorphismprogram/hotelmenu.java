package com.tnsif.polymorphismprogram;
class food {
	void prepare () {
		System.out.println("preparing food");
	}
}
class pizza extends food{
	@Override
	void prepare() {
		System.out.println("preparing pizza");
	}
	
}
class burger extends food{
	@Override
	void prepare() {
		System.out.println("preparing burger");
	}
	
}

public class hotelmenu {
	public static void main(String[] args) {
		food f = new food();
		f.prepare();
		pizza c= new pizza();
		c.prepare();
		burger b =new burger();
		b.prepare();
		
	}

}
