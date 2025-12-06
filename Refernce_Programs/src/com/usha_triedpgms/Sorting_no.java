package com.usha_triedpgms;

public class Sorting_no {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n[]= {10,45,5,7};
		for (int i=0;i<=n.length-1;i++)
		{
			for (int j=i+1;j<=n.length-1;j++)
			{
				int temp=0;
				if(n[i]>=n[j])
				{
					temp=n[i];
					n[i]=n[j];
					n[j]=temp;				
				}
			}
			System.out.println(n[i]);
		}
		
	}

}
