package Java_sample;

public class Fibo_series {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		System.out.println(" Fibonacci series");
		int n=0;
		int n1=1;
		int sum=0;
		System.out.println(+n+"   "+n1);
		for (int i=2;i<=10;i++)
		{
			sum=n+n1;
			System.out.println( "  " +sum);
			n=n1;
			n1=sum;
			
			
		}

	}

}
