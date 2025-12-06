package com.Interviewjavaprograms;

public class String_Occurance_Star {
public static void main(String[] args) {
	String s="java*selenium*api*git";
	char[] c = s.toCharArray();
	int count = 0;
	
	for (int i = 0; i < s.length(); i++)
	{
		for (int j = i+1; j < s.length(); j++)
		{
		
		if ((c[i]=='*')&&(c[j]=='*'))
		{
			count++;
		}
			
	}
		
	}
	System.out.println("Count:"+count);	

}
}
