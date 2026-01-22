package com.jsp.oms;

public class Vadapav extends order {

	@Override
	public void PrepareFood() {
		System.out.println("Your order is Processing.......");
		
	}

	@Override
	public double getbill() {
		// TODO Auto-generated method stub
		return 20.0;
	}
	public void Seasoing() {
		System.out.println("Adding chatani");
	}

}
