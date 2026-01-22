package com.jsp.oms;

public abstract class order {
	public abstract void PrepareFood();
	public abstract double getbill();
	public void ExtraCheese()
	{
		System.out.println("Your Want add Extra Cheese");
	}
	public  void Seasoing() {
		System.out.println("Adding seasoning");
	}

}
