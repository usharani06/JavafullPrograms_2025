package Overload_riding;

public class Over_riding 
{
	public void add(int a, int b)
	{
		
		int c=a+b;
		System.out.println(c);
	}
	public void sub(int a,int b)
	{
		int c=a-b;
		System.out.println(c);
	}
	
public class Over_riding2 extends Over_riding 
{
	public void add(int a,int b)
	{
		System.out.println(" Value changed after Over riding ");
		int c=a+b;
		System.out.println(c);
	}
	public void sub(int a,int b)
	{
		System.out.println("Value changed after Over riding");
		int c=a-b;
		System.out.println(c);
	}
}	
public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Over_riding O=new Over_riding();
		O.add(10,20);
		O.sub(10, 20);

	}
}


	

