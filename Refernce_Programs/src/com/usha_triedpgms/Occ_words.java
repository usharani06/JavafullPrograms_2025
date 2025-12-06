package com.usha_triedpgms;

public class Occ_words {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s="java is  a programming java programming";
		int[] freq=new int[s.length()];
	    String[] sp = s.split(" ");
		for(int i=0;i<sp.length;i++)
		{
			int count=0;
			if(freq[i]!=-1)
			{
			for ( int j=0;j<sp.length;j++)
			{
				if(sp[i]==(sp[j]))
				{
					count++;
					freq[j]=-1;
					break;
					
				
				}
			}
				
				if(count!=0) 
						{
							System.out.println(sp[i]+"------"+count);
//							break;
						}
			
			}
			
			
			}
		}
		}
	