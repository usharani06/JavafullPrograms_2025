package com.usha_triedpgms;


public class Upper_Lower_case
{

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		System.out.println("Count Upper & Lower case");
		String s= " Welcome TO UpPer aND Lower Case COUNT";
		//String upper="";
		int upper=0;
		int lower=0;
		//String lower="";
		for (int i=0;i<=s.length()-1;i++)
		{
			char ch=s.charAt(i);
			if((ch>=65) && (ch<=90))
			{
				//upper=upper+ch;
				 upper++;
			}
			else
			{
				//lower=lower+ch;
				lower++;
			}
		}
		
			System.out.println(upper);
			System.out.println(lower);
		}
	}
			
	
	
