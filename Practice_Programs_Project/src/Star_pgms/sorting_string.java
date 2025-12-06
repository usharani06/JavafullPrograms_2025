package Star_pgms;


public class sorting_string {

	public static void main(String[] args) 
	{
		
		String arr[] = { "Usha","Papa","mom","dad" };
		int a[]= {1,2,3,7};
		int t=0;
		String t1=null;

		/*
			// Sorts arr[] in ascending order
			Arrays.sort(arr);
			System.out.printf("Modified arr[] : \n%s\n\n",
            Arrays.toString(arr));

			// Sorts arr[] in descending order
			Arrays.sort(arr, Collections.reverseOrder());

			System.out.printf("Modified arr[] : \n%s\n\n",
            Arrays.toString(arr));
            */
		for(int i=0;i<=a.length;i++)
		{
			for (int j=i+1;j<=a.length;j++)
			{
				if (a[i]<a[j])
				{
					t=a[i];
					a[i]=a[j];
					a[j]=t;
					t1=arr[i];
					arr[i]=arr[j];
					arr[j]=t1;
				}
					
			}
		}
		for (String a1 : arr){
			System.out.println("------");
			System.out.println(a1);
		}
	}
}
		
	
