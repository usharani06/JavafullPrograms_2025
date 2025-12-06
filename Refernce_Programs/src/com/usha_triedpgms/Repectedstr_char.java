package com.usha_triedpgms;

import java.util.Scanner;

public class Repectedstr_char {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println(" Enter String :");
		String s=sc.next();
		char c[]=s.toCharArray();
		int count=1;
		for (int i=0;i<s.length();i++)
		{
			for(int j=i+1;j<s.length();j++)
			{
				if(c[i]==c[j])
				{
					System.out.println("Duplicate character in the string is : "+c[i]);
					count++;
					break;
				}
			}
		}
				while(count>0)
				{
					System.out.println("Duplicate character count is :"+count);
					break;
				}
			}
		}
		

	


