package com.Sample;


public class Palindrome_numPgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=164641;
		int s=n;
		int rev=0;
		while(n!=0)
		{
			rev=rev*10+n%10;
			n=n/10;
		}
		System.out.println("Orginal number :"+s);
		System.out.println("Reversed Number :" +rev);
		if(s==rev)
		{
			System.out.println("Number is a palindrome");
		}
		else
		{
			System.out.println("Not a Palindrome");
		}

	}

}
