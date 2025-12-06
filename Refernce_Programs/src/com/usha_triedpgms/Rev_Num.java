package com.usha_triedpgms;

public class Rev_Num {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n=123456;
		int rev=0;
		while(n!=0)
		{
			rev=rev*10+n%10;
			n=n/10;
		}
		System.out.println(rev);

	}

}
