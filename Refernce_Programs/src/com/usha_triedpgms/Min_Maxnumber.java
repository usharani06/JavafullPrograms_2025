package com.usha_triedpgms;

import java.util.Iterator;

public class Min_Maxnumber {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n[]= {10,20,12,9,1};
		int min=n[1];
		int max=n[1];
		int temp=0;
		for (int value : n) 
		{
			if(value>max)//10>0
			{
				  max=value;
				 
			}
			else if (value<min)
			{
				min=value;
			}
			
		}
		System.out.println("Print Maximun value :"+max);
		System.out.println("Print Minimun value :"+min);
			
		}

	}


