package com.usha_triedpgms;

import java.util.Arrays;

public class Annagram_pgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="usha";
		String s2="ashu";
		char[] lowerCase_s1 = s1.toLowerCase().toCharArray();
		char[] lowerCase_s2 =s2.toLowerCase().toCharArray();
		Arrays.sort(lowerCase_s1);
		Arrays.sort(lowerCase_s2);
		if(Arrays.equals(lowerCase_s1, lowerCase_s2))
		{
			System.out.println("Given string is an Annagram");
		}
		else
		{
			System.out.println("Givern string is not an Annagram");
		}

	}

}
