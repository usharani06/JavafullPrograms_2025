package String_Order;



public class Sorting_pgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,4,7};
		String []s= {"usha","ashu","reshu","chitra"};
		int i;
		for(i=0;i<a.length;i++)
		{
				for(int j=i+1;j<a.length;j++)
			{
				if(a[i]<a[j])
				{
					int t=a[i];
						a[i]=a[j];
						a[j]=t;
					String temp=s[i];
						s[i]=s[j];
						s[j]=temp;
					
				}
				
			}
				
		}
		
		for (String value : s) 
		{
			System.out.println(value);
		}
	}

}
