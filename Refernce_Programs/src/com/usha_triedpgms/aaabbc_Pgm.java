package com.usha_triedpgms;
public class aaabbc_Pgm {
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s="aaabbbbcceee";
		int[] feq=new int[s.length()];
		for (int i=0;i<=s.length()-1;i++)
		{
			int count=0;
			if(feq[i]!=-1)
			{
				for(int j=0;j<=s.length()-1;j++)
				{
									
					if(s.charAt(i)==s.charAt(j))
					{
						count++;
						feq[j]=-1;
					}
				}
				System.out.print(s.charAt(i)+""+count);
			}
						
		}
	}

}
