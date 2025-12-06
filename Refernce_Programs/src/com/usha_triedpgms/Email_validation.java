package com.usha_triedpgms;

import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class Email_validation {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		String s= sc.next();
		String regrex="^[a-zA-Z-_0-9]+@[a-zA-Z]+.[a-zA-Z]+$]";
		Pattern p= Pattern.compile(regrex);
		if(p.matcher(regrex).matches())
		{
			System.out.println("Valid Email id");
		}
		else
		{
			System.out.println("invalid Email id");
		}

	}

}
