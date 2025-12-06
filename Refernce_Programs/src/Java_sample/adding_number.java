package Java_sample;



public class adding_number {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int n=12345;
		int sum=0;
		while(n>0)
		{
			 sum=sum+n%10;// removed last digit 
			 System.out.println("Sum"+sum);
			  n=n/10; // number after last digit removed
		
		}
			System.out.println(sum);
	}

}
