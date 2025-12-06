package com.usha_triedpgms;

public class count_repchar {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s="welcome";
		int count=1;
		int len=s.length();
		char []c=s.toCharArray();
		for(int i=1;i<=len-1;i++)
		{
			for(int j=i+1;j<=len-1;j++)
			{
				if(c[i]==c[j])
				{
					System.out.println("Duplicate character is : "+c[i]);
					count++;
					
			}
		}
		}
			if(count!=0)
			{
				System.out.println(count);
			}
		}
	}
		
		




