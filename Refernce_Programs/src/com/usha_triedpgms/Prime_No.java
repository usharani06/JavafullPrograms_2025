package com.usha_triedpgms;

public class Prime_No {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int num=11;
		for(int i=2;i<=num;i++)
		{
			if(num%i==0)
			{
				System.out.println("Not a prime");
				return;
			}
			else
			{
				System.out.println("is a prime");
				return;
			}
		}
		System.out.println("--------------------");
		//int num=20;
		
	
	}
}
