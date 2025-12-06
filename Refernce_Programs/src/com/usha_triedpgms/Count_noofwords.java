package com.usha_triedpgms;

import java.util.Iterator;

public class Count_noofwords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello How are you Hope you doing well ";// count words in string
		//String s="Hello"; // count character in string then if not required 
		int count=1;
		for(int i=0;i<=s.length()-1;i++)
		{
			if((s.charAt(i)==' ')&&(s.charAt(i+1)!=' '))
			{
				count++;
			}
		}
		System.out.println("Number of words :"+count);
		
		}

}
