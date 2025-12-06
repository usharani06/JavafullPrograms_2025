package Java_sample;

public class Amstrong_no {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		int n=153;
		int count=0;
		int num;
		int product=1;
		int sum=0;
		while(n>=0)
		{
			n =n/10;
			count++;
		}
		while(n>0)
		{
			int last=n%10;
			for (int i=1;i<=count;i++)
			{
				  product = product*last;
			}
		}
		 sum=sum+product;
		n=n/10;
		if(sum==product)
			System.out.println("given number is amstrong");
	}

}
