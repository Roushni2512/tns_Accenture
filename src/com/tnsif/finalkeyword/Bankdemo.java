package com.tnsif.finalkeyword;
abstract class BankAccount{
	double balance=10000;
	abstract void deposit(double amount);
	abstract void withdraw(double amount);
	void display() {
		System.out.println("current balance : "+balance);
	}
}
class savingAccount extends BankAccount{

	@Override
	void deposit(double amount) {
		balance=balance+amount;
		System.out.println(amount+" deposited successfully");		
	}

	@Override
	void withdraw(double amount) {
		if(amount<=balance) {
			balance=balance-amount;
			System.out.println(amount+" withdraw successfully");
		}
		else {
			System.out.println("isufficient balance");
		}		
	}
	
}
public class Bankdemo {
	public static void main(String[] args) {
		savingAccount s=new savingAccount();
		s.display();
		s.deposit(5000);
		s.withdraw(2000);
		s.display();		
	}

}
