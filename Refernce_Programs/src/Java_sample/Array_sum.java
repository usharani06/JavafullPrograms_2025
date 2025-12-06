package Java_sample;

public class Array_sum {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method 
		int n[]= {10,1,2,5};
		int num=10125;
		int sum=0;
		int sum1=0;
		for(int i=0;i<n.length;i++)
		{
			sum=sum+n[i];
		}
		System.out.println("Sum of array is:"+sum);   
		
		System.out.println("-----------------------------");
		System.out.println("sum of array in normal number");
		System.out.println("------------------------------");
		while(num!=0)
		{
			sum1=sum1+num%10;
			num=num/10;
		}
		System.out.print("Sum of number :"+sum1);
	}
	

}
