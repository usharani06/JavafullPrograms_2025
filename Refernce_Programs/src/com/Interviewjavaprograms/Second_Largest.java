package com.Interviewjavaprograms;

public class Second_Largest {

	public static void main(String[] args) 
	{
		int s[]= {97,34,9,7};
		int size=s.length;
		for(int i=0;i<size;i++)
		{
			for (int j=i+1;j<size;j++)
			{
				//System.out.println(+s[j]);
				if(s[i]>s[j])
				{
					int temp =s[i];
					s[i]=s[j];
					s[j]=temp;
					
									
				}
				System.out.println(s[i]);
				System.out.println(s[j]);
				System.out.println("-------------");
				
			}
					
		}
		System.out.println("Second Largest"+s[size-2]);
		
	

	}

}
