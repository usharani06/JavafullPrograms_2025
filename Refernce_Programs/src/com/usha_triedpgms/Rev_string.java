package com.usha_triedpgms;

public class Rev_string {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		 String s="world is beautiful";
		 String t="java is language";
		 String rev="";
		 String[] sp= s.split(" ");
		 for(int i=sp.length-1;i>=0;i--)
		 {
			System.out.print(sp[i]+ " ");
		 }
		 System.out.println(rev);
		 System.out.println("Another method of rev");
		 for(int i1=t.length()-1;i1>=0;i1--)
		 {
			 System.out.print(t.charAt(i1));
		 }
	}

}
