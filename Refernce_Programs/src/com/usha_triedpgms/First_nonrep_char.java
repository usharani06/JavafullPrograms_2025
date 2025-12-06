package com.usha_triedpgms;

import java.util.Scanner;

public class First_nonrep_char {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
	/*	Scanner sc= new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=sc.next();*/
		//char[] c=s.toCharArray();
		String s= "usharani";
		
		for(int i=0;i<=s.length()-1;i++)
		{	
			boolean flag = true;
			for(int j=0;j<=s.length()-1;j++)
			{
				if(i!=j&& s.charAt(i)==s.charAt(j))
				{
					flag=false;
					
				}
			}
			if(flag)
			{
				System.out.println(s.charAt(i));
			break;
			
		}
		
			
		}
		
	}
	
}

