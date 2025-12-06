package Java_sample;

public class duplicate_inarray {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s[]= {"mom","dad","papa","papa"};
		int count=1;
		 for(int i=0;i<=s.length-1;i++)
		{
			for(int j=i+1;j<=s.length-1;j++)
			{
				
				if(s[i]==(s[j]))
				{
					count=count+1;
					System.out.println("Duplicate value is:" +s[i]);
					break;
				}     
								
			}
		}
		
		 if(count!=0)
			{
				System.out.println("Duplicate word is repected at "+count+" times");
			}
		 				
			}
		}


	

