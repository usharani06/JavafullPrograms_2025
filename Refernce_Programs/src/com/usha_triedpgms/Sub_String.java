package com.usha_triedpgms;

public class Sub_String {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s[]= {"sunday","Monday","Tuesday"};
		String output[]=new String[s.length];
		for (int i=0;i<s.length;i++)
		{
			output[i]=s[i].substring(0,3);
		}
		for (String day : output)
		{
			System.out.println(day);
		}
		

	}

}
