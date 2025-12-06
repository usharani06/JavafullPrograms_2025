package Java_sample;

public class Factorial_no {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int n=5;
		int fact=n;
		while(n>1)
		{
			n--;
			fact=fact*n;
			
		}
		System.out.println(fact);
	}
	
	
	}
	// 5*4*3*2*1=20*3*2*1=60*2*1