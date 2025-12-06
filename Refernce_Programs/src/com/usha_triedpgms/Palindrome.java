package com.usha_triedpgms;

public class Palindrome {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		System.out.println("Palindrome with String ");
		String s="ashu";
		String s1=s;
		 String rev="";
		 for(int i=s.length()-1;i>=0;i--)
		 {
			 rev=rev+s.charAt(i);
		 }
		 System.out.println(rev);
		 if(s1.equals(rev))
		 {
			 System.out.println("String is a palindrome");
		 }
		 else
			 System.out.println(" String Not a Palindrome");
		 System.out.println("+++++++++++++++++++++++++++++++++++++");
		 System.out.println("Palindrome using numbers");
		 System.out.println("+++++++++++++++++++++++++++++++++++++");
		 int n=141;
		 int n1=n;
		 int rev1=0;
		 while(n!=0)
		 {
			 rev1=rev1*10+n%10;
			 n=n/10;
	 	 }
		 System.out.println(rev1);
		 if(n1==rev1)
		 {
			 System.out.println("Entered number  is a palindrome");
		 }
		 else
			 System.out.println(" Enterned number is  Not a Palindrome");
	}
	
	
	

}
