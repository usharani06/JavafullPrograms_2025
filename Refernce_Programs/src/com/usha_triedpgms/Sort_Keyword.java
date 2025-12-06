package com.usha_triedpgms;


import java.util.Arrays;
import java.util.Collections;


public class Sort_Keyword {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s[]= {"mom","dad","papa"};
		String s1[]= {"mom","dad","papa","ashu"};
		System.out.println("Ascending order");
		Arrays.sort(s);								//for sorting
		System.out.println(Arrays.toString(s));		//for printing the string
		System.out.println("descending order");
		Arrays.sort(s1,Collections.reverseOrder());
		System.out.println(Arrays.toString(s1));
		
		

	}

}
