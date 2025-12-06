package com.usha_triedpgms;

public class Remove_digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Arupp626uko101ttai ";
	/*	System.out.println(" Printing number");
		for(int i=0;i<s.length()-1;i++)
		{
			int count=1;
			//char c=s.charAt(i);
			if((s.charAt(i)>='0')&& (s.charAt(i)<='9'))
			{
				System.out.print(s.charAt(i));
			}
					}*/
		
	System.out.println("Printing Alphabets");
	
	for(int i=0;i<s.length()-1;i++)
	{
		if((s.charAt(i)>='a')&& (s.charAt(i)<='z'))
		{
			System.out.print(s.charAt(i));
		}
		else if((s.charAt(i)>='A')&& (s.charAt(i)<='Z'))
		{
			System.out.print(s.charAt(i));
		}
	}
	
}

}
