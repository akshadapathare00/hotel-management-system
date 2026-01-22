package com.jsp.oms;

public class Burger extends order {

	@Override
	public void PrepareFood() {
		System.out.println("Your order is Processing.......🍔🍔");
		
	}

	@Override
	public double getbill() {
		
		return 79.0;
	}

}
