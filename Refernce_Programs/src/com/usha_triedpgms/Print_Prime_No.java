package com.usha_triedpgms;

public class Print_Prime_No {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		for(int n=2;n<=20;n++)
		{
			int count=0;
			for(int i=1;i<=n;i++)
			{
				if(n%i==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.println(n);
			}
		}
		
	}
	
}
