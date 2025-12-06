package com.usha_triedpgms;

public class UppertoLower {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s="HeLLo";
		StringBuilder temp=new StringBuilder();
		for(int i=0;i<=s.length()-1;i++)
		{
			char c=s.charAt(i);
			if(Character.isUpperCase(c))
			{
				temp.append(Character.toLowerCase(c));
			}
			else if (Character.isLowerCase(c))
			{
				temp.append(Character.toUpperCase(c));
				
			}
		}
		System.out.println(temp);

	}

}
