package Java_sample;

import java.util.Arrays;

public class Array_Lenghtcomp {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n1[]= {1,2,3,4};
		int n2[]= {1,2,3,4};
		boolean Status = Arrays.equals(n1, n2);
		if(Status==true)
		{
			System.out.println(" Arrays are equal");
		}
		else
		{
			System.out.println("Arrays are not equal");
		}

	}

}
