package com.Sample;

public class Printing_alp {

	public static void main(String[] args)
	{
		char c=65;
		// TODO Auto-generated method stub
		for (int i=1;i<=26;i++)
		{
			for( int j=0;j<=i;j++)
			{
				System.out.print((char)c);
			}
			c++;
			System.out.println();
			
		}

	}

}
