package com.Sample;

public class Swapping {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		// swapping using Temp variable
		int a=10;
		int b=30;
		int temp;
		 temp=a;
		 a=b;
		 b= temp;
		 System.out.println("a value :" +a);
		 System.out.println("B value :"+b);
		 
		 System.out.println("=================== ");
		 System.out.println("Swapping withou temp");
		 
		 a=a+b;
		 b=a-b;
		 a=a-b;
		 System.out.println("a value :" +a);
		 System.out.println("B value :"+b);
		 

	}

}
