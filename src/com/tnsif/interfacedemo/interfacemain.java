package com.tnsif.interfacedemo;
class smartlight implements smartdevice{

	@Override
	public void turnON() {
		System.out.println("smart light on");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void turnOFF() {
		System.out.println("smart light off");
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getStatus() {
		System.out.println("smart light is  in standy mood");
		// TODO Auto-generated method stub
		
	}
	
	
}

public class interfacemain {
	public static void main(String[] args) {
		smartdevice d= new smartlight();
		d.turnON();
		d.turnOFF();
		d.getStatus();
	}

}
