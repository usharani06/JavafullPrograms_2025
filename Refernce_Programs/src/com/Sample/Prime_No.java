package com.Sample;



public class Prime_No {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n=5;
		int p=0;
		while(n>1)
		{
			for(int i=1;i<=n;i++)
			{
				if(n%i==0)
				{
					p++;
				}
			}
			if(p==2)
			{
				System.out.println("Prime No");
			}
			else
			{
				System.out.println("Not a prime No");
		}}
	}
}
				
