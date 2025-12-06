package com.usha_triedpgms;

public class Vowels_count {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s="education";
		
		for (int i=0;i<=s.length()-1;i++)
		{
			//int count=0;
			char c=s.charAt(i);
			
			char ch=Character.toLowerCase(c);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='O'||ch=='u')
			{
				System.out.print(ch+"  ");
				
			}
			//System.out.print(count);
				
		}
			
	}

}
