package com.jsp.oms;

public class Pizza extends order  {

	@Override
	public void PrepareFood() {
		System.out.println("Your order is Processing.......🍕🍕");
		
	}

	@Override
	public double getbill() {
		return 120.0;
		
	}

	public void ExtraCheese()
	{
		System.out.println("Your Want add Extra Cheese");
		System.out.println("Extra Cheese price :  50rs");
		
	}
	public void Seasoing() {
		System.out.println("Adding Oregano and Chilli Flakes to the Pizza.");
		
	}

}
