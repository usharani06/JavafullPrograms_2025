package com.usha_triedpgms;



public class count_allchar {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s="apple";
		int[] fre=new int[s.length()];
	//	char[] s1=s.toCharArray();
		//System.out.println(s1);
		String s2[]=s.split("");
		for(int i=0;i<=s2.length-1;i++)
		{
			
			int count=1;
			if(fre[i]!=-1)
			{
			for(int j=i+1;j<s2.length;j++)
			{
				if(s2[i].equals(s2[j]))
				{
					
					count++;
					fre[j]=-1;
					break;
					
				}
					
			}
			}
			if(fre[i]!=-1 )
				System.out.println(s2[i]+" ------ "+count);
			
		}
		
	
		
	}
		
}