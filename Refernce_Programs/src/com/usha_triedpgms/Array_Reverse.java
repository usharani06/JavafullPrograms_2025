package com.usha_triedpgms;

import java.util.Scanner;

public class Array_Reverse {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		System.out.println("Array Reverse Program");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size");
		int size=sc.nextInt();
		System.out.println("Enter the array :");
		int a[]= new int[size];
		for (int i=0;i<size;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Reversed array is ");
		for (int i=a.length-1;i>=0;i--)
		{
			System.out.println(a[i]+" ");
		}

	}

}
