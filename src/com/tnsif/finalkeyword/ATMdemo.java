package com.tnsif.finalkeyword;
abstract class ATM{
	abstract void withdraw() ;
	
	abstract void deposit();
	void display() {
		System.out.println("welcom to SBI ATM");
		
	}
}
class SBIATM extends ATM{

	@Override
	void withdraw() {
		System.out.println("money withdraw successfully");
		// TODO Auto-generated method stub
		
	}

	@Override
	void deposit() {
		System.out.println("money deposited sucessfully");
		// TODO Auto-generated method stub
		
	}
	
}


public class ATMdemo {
	public static void main(String[] args) {
		SBIATM s=new SBIATM();
		s.deposit();
		s.withdraw();
		s.display();
	}

}
