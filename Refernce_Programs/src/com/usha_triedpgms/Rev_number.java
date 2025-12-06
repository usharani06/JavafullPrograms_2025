package com.usha_triedpgms;

public class Rev_number {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n=164641;
		//int s=n;
		int rev=0;
		while(n!=0)
		{
			 int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
					
		}
		
		System.out.println("Reversed Number :" +rev);
	}
	

}
