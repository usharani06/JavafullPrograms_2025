package Java_sample;

public class Perfect_No {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=28;//
		int sum=0;
		for(int i=1;i<n;i++)
		{
			if(n%i==0) //2%2==0
			{
				sum=sum+i;// 2=0+2
			}
		}
		if(sum==n)// 2==28
		{
			System.out.println("Perfect number");
		}
		else 
		{
			System.out.println("Not a perfect number");
		}
		
	}
	
}
			
