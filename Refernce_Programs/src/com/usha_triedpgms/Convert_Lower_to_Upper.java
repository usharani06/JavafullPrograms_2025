package com.usha_triedpgms;

public class Convert_Lower_to_Upper {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s="USHA Rani";
		StringBuilder convert= new StringBuilder();
		//int length= s.length();
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(Character.isUpperCase(c))
			{
				convert.append(Character.toLowerCase(c));
			}
			else if(Character.isLowerCase(c))
			{
				convert.append(Character.toUpperCase(c));
			}
		}
		System.out.println(convert.toString());
		
		

	}

}
