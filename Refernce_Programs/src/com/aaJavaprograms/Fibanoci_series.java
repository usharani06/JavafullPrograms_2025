package com.aaJavaprograms;

import java.util.Scanner;

public class Fibanoci_series {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		System.out.println("Enter the value :");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int first =0;
		int second=1;
		for(int i=0;i<=n;i++)
		{
			System.out.println(first);
			int next= first+second;
			first=second;
			second=next;
			
		}
		

	}

}
