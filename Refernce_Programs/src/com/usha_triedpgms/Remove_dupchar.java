package com.usha_triedpgms;

import java.awt.image.RescaleOp;

public class Remove_dupchar {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s="usharanir";
		//String r=0;
		
		String result="";
		for(int i=0;i<=s.length()-1;i++)
		{
			String c =""+ s.charAt(i);// blank space is for converting charAt so it is converted into  string datatype 
			if(result.contains(c))// contains is a keyword for comparison
			{
				continue;
			}
			result=result+c;
		}
		System.out.println(result);
	}
}
