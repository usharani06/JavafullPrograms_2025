package com.usha_triedpgms;
public class Count_dup {
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s="India is my country India";
		String[] sp = s.split(" ");
		int count=1;
		int[] n= new int [s.length()-1];
		for (int i=1;i<=sp.length-1;i++)
			{
				if(n[i]!=-1)
				{
					for(int j=i+1;i<sp.length-1;j++)
					{
						if(sp[i].equals(sp[j]))
						{
							count++;
							n[j]=-1;
							//System.out.println(n[j]);
														
						}
					else if(n[j]>=-1)
					{
						System.out.println(sp[i]+"----"+count);
					}
				}
				}
			}		
	}		
				
				}
			
	
					

	
