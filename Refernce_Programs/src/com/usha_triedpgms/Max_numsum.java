package com.usha_triedpgms;

public class Max_numsum {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int a[]= {1,19,2,7};
		int sum=0;
		int max1=0;
		int max2=0;
		for (int num : a) {
			
		 	 if(num>max1)//1>0
			 {
				 max2=max1;
				 max1=num; // max1=11
			 }
		 	 else
		 	 {
		 		 max2=num;
		 	 }
		 	 
		 }
		System.out.println("Maxmum :"+max1);
		
		sum= max1+max2;
	 	 System.out.println("sum of largest two number:"+sum);
	 	 int sub=max1-max2;
	 	 System.out.println("sub of largest two number :"+sub);
	 	 
		}

	}


