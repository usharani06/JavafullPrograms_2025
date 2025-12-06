package com.usha_triedpgms;

import java.util.Arrays;
import java.util.Collections;

import Java_sample.sorting_array;

public class second_largesno
{

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n[]= {10,12,1,89,36,99};
		int len=n.length;
	/*	Arrays.sort(n);
		System.out.println(" Second largest number using Sorting Keyword");
		System.out.println(n[len-2]);
		int flargest=0;  // first Largest
		int slargest=0;  //second largest
		//int i=2;
		if(n[0]>n[1])
		{
			flargest=n[0];
			slargest=n[1];
		}
		else if(n[0]<n[1])
		{
			flargest=n[0];
			slargest=n[1];
		}
		for(int i=2;i<=n.length-1;i++)
		{
			if(n[i]>flargest)
			{	
				slargest=flargest;
				flargest=n[i];
			}
			else if(n[i]<slargest)
			{
				flargest=slargest;
				slargest=n[i];
			}
		}
		System.out.println("First Largest Number in Array:" +flargest);
		System.out.println("Second Largest Number in Array :"+slargest);
		int sum=0;
		sum=flargest+slargest;
		System.out.println("sum of to numbers:"+sum);*/
		for(int i=0;i<len;i++)
		{
			for(int j=i+1;j<len;j++)
			{
				if(n[i]<n[j])
				{
					int temp=n[i];
					n[i]=n[j];
					n[j]=temp;
				}
			}
		}
		for(int a:n)
			{
				System.out.println(a);
		}
	
		System.out.println("Second Largest" + n[1]);
			
	}

}
