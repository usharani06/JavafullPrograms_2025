package com.usha_triedpgms;

import java.util.Scanner;

public class Lower_uppcount {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		System.out.println("Enter the string :");
		Scanner s=new Scanner(System.in);
		String string=s.next();
		String lower="";   
		String upper="";
		int upperc=0;
		int lowerc=0;
		int count=0;
		for(int i=0;i<=string.length()-1;i++)
		{
			char c=string.charAt(i);
			if((c>=65) && (c<=96))
			{
				upper=upper+c;
				upperc++;
			}
			else
				lower=lower+c;
				lowerc++;
			
		}
		System.out.println("Upper case letter are : " +upper+"case Count is --->"+upperc);
		System.out.println("Lower case letter are :" +lower+"Count is ---->"+lowerc);

	}

}
