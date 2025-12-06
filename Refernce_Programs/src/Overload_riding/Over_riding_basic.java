package Overload_riding;

public class Over_riding_basic
{
	public void Method1()
	{
		System.out.println("Method1");
	}
	public void Method2()
	{
		System.out.println("Method2");
	}

public static class Over extends Over_riding_basic
{
	public void Method1()
	{
		System.out.println("Method1 in Over");
	}
	

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		/*Over O= new Over();
		O.Method1();
		O.Method2();*/
		Over_riding_basic r =new Over_riding_basic();
		r.Method1();
		r.Method2();

	}
	}
	}
