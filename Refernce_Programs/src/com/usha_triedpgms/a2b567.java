package com.usha_triedpgms;

public class a2b567 
{
	public static void main(String[] args) {
		String s = "a2b567";
		String result = "";
		char letter = 0;
		
		for (int i=0; i<s.length(); i++) {
			char ch =  s.charAt(i);
			if (Character.isDigit(ch)) {
				int count = Character.getNumericValue(ch);
			//	int count = ch - '0';
				for (int j = 0; j<count; j++)
				{
					System.out.print(s.charAt(i-1));
				}
			}		
		}
	}

}
