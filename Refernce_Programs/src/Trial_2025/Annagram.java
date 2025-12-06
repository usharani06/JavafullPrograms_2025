package Trial_2025;

import Java_sample.sorting_array;

public class Annagram {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s1= "Helo";
		String s2= "heloi";
		String s3=s1.toLowerCase();
		String s4=s2.toLowerCase();
		for (int i=s3.length()-1;i>=0;i--)
		{
			s3=s3+s3.charAt(i);
		}
		for (int i=s4.length()-1;i>=0;i--)
		{
			s4=s4+s4.charAt(i);
			}
		if(s3.equals(s4))
		{
			System.out.println("Annagram");
		}
		else
		{
			System.out.println("Not an annagram");
		}

		

	}

}
