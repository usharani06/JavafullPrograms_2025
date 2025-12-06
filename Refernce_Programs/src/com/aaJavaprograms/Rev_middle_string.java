package com.aaJavaprograms;

import java.util.Scanner;

public class Rev_middle_string {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s="usha RanI kumar";
		String part[]=s.split(" ");
		String Rev=" ";
		System.out.println("Reverseing the second word ");
		//if(part.length>2)
	//	{
		//	System.out.println("Reverseing the second string");
		//}
	    String middle_word=part[1];
	    
	    System.out.print("second String :" +middle_word);
	      for(int i=middle_word.length()-1;i>=0;i--)
	    {
	    	
	    	 Rev=Rev+middle_word.charAt(i);
	    	
	    }
	    System.out.println("Reversed :" +Rev);
		

	}

	}


