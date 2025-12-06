package com.usha_triedpgms;

public class Convert_capital_Firstletter {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s="hello WORLD";
		 s=" "+s;
		 String temp = " ";
		//StringBuilder upperCase= new StringBuilder();
		for (int i=0;i<=s.length()-1;i++)
		{
			if(s.charAt(i)==' '&&s.charAt(i+1)!=' ')
			{
				temp=temp+Character.toUpperCase(s.charAt(i+1));
				i++;
			}
			else
			{
				temp=temp+s.charAt(i);    
			}
		}
		System.out.println(temp);

	}

}
