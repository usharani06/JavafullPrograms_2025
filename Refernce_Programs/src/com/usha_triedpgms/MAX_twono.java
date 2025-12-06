package com.usha_triedpgms;

import java.util.Arrays;

import javax.swing.SizeSequence;

public class MAX_twono {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int n[]= {10,12,34,77};
		int M1=0;
		int M2=0;
		//Arrays.sort(n);
		for (int i : n)
		{
			
			if(i>M1)//10>0
			{
				M2=M1;
				M1=i;
				
			}
			else
			{
				M2=i;
			}
			
		}
		System.out.println(M1);
		System.out.println(M2);
	

	}

}
