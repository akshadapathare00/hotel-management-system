package com.jsp.oms;

public class ChickenBiryani  extends order{

	@Override
	public void PrepareFood() {
		System.out.println("Your order is Processing.......");
		
	}

	@Override
	public double getbill() {
		// TODO Auto-generated method stub
		return 250.0;
	}
}
