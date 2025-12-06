package com.usha_triedpgms;

public class Missing_no_array {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n[]= {1,2,3,5};
		//sum of all number in array
		//sum of number between starting/ending
		// difference of two sum is the missing number
		int sum1 = 0,sum2=0;
		for(int i=0;i<=n.length-1;i++)
		{
			sum1=sum1+n[i];
		}
		System.out.println("Sum of array :"+sum1);

	
		for(int i=1;i<=5;i++)
		{
			sum2=sum2+i;	
		}
	
		System.out.println("sum of Range between the values"+sum2);
		
		int sum3=sum2-sum1;
		System.out.println("Missing no is :"+sum3);
	}
	

}
