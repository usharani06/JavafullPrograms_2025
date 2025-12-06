package com.usha_triedpgms;

public class Mul_HigLow_num {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n[]= {5,20,0,15};
		int max=n[1];
		int min=n[1];
		for (int i : n)
		{
			System.out.println(i);
			if(i>=max)// 5>=10
			{
				max=i;
			}
			else if (i<=min)
			{
				min=i;
			}
			
		}
		System.out.println("Minimun Value: "+min);
		System.out.println("Maximun Value: "+max);
		int mul=max*min;
		System.out.println("Mul of min and max number is :"+mul);

	}

}
