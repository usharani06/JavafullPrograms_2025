package com.usha_triedpgms;

import java.util.Scanner;

public class Remove_whitespace {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
	        Scanner sc = new Scanner(System.in);
	         
	        System.out.println("Enter input string to be cleaned from white spaces...!");
	         
	        String inputString = sc.nextLine();
	         
	        String stringWithoutSpaces = inputString.replaceAll(" ", "");
	         
	        System.out.println("Input String : "+inputString);
	         
	        System.out.println("Input String Without Spaces : "+stringWithoutSpaces);
	         
	      
	    }

	}


