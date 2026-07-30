package com.tnsif.interfacedemo;
class tv implements remote{

	@Override
	public void powerON() {
		System.out.println("lgtv is switching on");
		// TODO Auto-generatemethod stub
		
	}

	@Override
	public void powerOFF() {
		System.out.println("lgtv is switching off");
		// TODO Auto-generated method stub
		
	}
	


}
public class LGTV {
	public static void main(String[] args) {
		remote r=new tv();
		r.powerON();
		r.powerOFF();
	}
}
