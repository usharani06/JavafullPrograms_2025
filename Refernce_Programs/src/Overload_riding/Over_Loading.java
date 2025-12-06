package Overload_riding;

public class Over_Loading 
{
	public void add(int a,int b)
	{
		
		int c=a+b;
		System.out.println(c);
	}
	public void add(String s)
	{
		System.out.println("Method Over loading");
	}

	public static void main(String[] args)
	{
		Over_Loading o=new Over_Loading();
		o.add(10,20);
		o.add(null);
	}
}

