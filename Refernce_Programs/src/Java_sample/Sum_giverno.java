package Java_sample;

public class Sum_giverno {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int n[]= {4,3,7,6};
		int sum=10;
		for(int i=0;i<=n.length;i++)
		{
			for (int j=i+1;j<n.length;j++)
			{
				int add=n[i]+n[j];
				//System.out.println("Addition of two values: "+add);
				if(add==sum)
				{
					System.out.println("Value equal to sum :" +n[i]+"  " +n[j]);
				}
			
			}
		}

	}

}
