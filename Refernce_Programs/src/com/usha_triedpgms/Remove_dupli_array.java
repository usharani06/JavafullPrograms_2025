package com.usha_triedpgms;

import java.util.HashMap;
import java.util.HashSet;

public class Remove_dupli_array {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		/*-----------------Method 1--------------------
		String s[]= {"dad","usha","dad","usha"};
		for(int i=0;i<=s.length-1;i++)
		{
			for(int j=i+1;j<=s.length-1;j++)
			{
				if(s[i].equals(s[j]))
				{
					System.out.println("Duplicate Value :"+s[i]);
				}
				//System.out.print(s[i]+",");
			}
			
		}
		

	}*/
		//===================Method 2================
		String s1[]= {"dad","usha","dad","usha"};
		HashSet<String> map=new HashSet<String>();
		for (String f : s1) 
		{
			if(map.add(f)==false)
			{
				System.out.println("Duplicate Value :"+f);
			}
		}
	}

}
