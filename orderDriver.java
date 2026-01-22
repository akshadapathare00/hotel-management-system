package com.jsp.oms;
import java.util.Scanner;

public class orderDriver
{
	static double totalBill;

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		boolean flag=true;
		while(flag)
		{
			System.out.println("1.Pizza");
			System.out.println("2.Burger");
			System.out.println("3.Vadapav");
			System.out.println("4.Chicken Biryani");
			System.out.println("5.Receipt");
			
			System.out.println("6.Exit");
			System.out.println("Enter your choice: ");
			int choice=sc.nextInt();
			
		
		switch(choice)
		{
		case 1: 
		{
			order pizza=new Pizza();
			System.out.println("Enter quantity: ");
			int qty=sc.nextInt();
			pizza.PrepareFood();
			
			totalBill+=pizza.getbill()*qty;
			
			pizza.ExtraCheese();
			System.out.println("1. Yes\n2. No");
			
			int yes=sc.nextInt();
			if (yes == 1) {
				
				
				System.out.println("We are add Extra cheese");
				totalBill+=50;
			}
			pizza.Seasoing();
			System.out.println("Pizza Added!!");
			break;
		}
		case 2: 
		{
			order burger=new Burger();
			System.out.println("Enter quantity: ");
			int qty=sc.nextInt();
			burger.PrepareFood();
			totalBill+=burger.getbill()*qty;
			System.out.println("Burger Added!!");
			break;
		}
		case 3: 
		{
			order vadapav=new Vadapav();
			System.out.println("Enter quantity: ");
			int qty=sc.nextInt();
			vadapav.PrepareFood();
			totalBill+=vadapav.getbill()*qty;
			System.out.println("Vadapav Added!!");
			break;
		}
		case 4: 
		{
			order biryani=new ChickenBiryani();
			System.out.println("Enter quantity: ");
			int qty=sc.nextInt();
			biryani.PrepareFood();
			totalBill+=biryani.getbill()*qty;
			System.out.println("Chicken Biryani Added!!");
			break;
		}
		
		case 5:
		{
		System.out.println("Your total bill is: " + totalBill);
		break;
		}
		case 6: 
		{
			System.out.println("Do you want to exit?");
			System.out.println("1. Yes\n2. No");
			int exit = sc.nextInt();
			if (exit == 1) {
				flag = false;
				System.out.println("Thank you...😊");
				System.out.println("Visit again...👍😊");
			}
			break;
			
		}
		default:
			   System.out.println("Invalid choice");
		}
		}
		}
	}

		
		
		
		




