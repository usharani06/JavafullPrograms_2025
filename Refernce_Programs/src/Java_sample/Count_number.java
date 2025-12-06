package Java_sample;

public class Count_number {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int num=5894;
		int count=0;
		

	    while (num != 0) {
	      num = num/10;
	      num =num/10;
	      System.out.println(num);
	      count++;
	    }

	   // System.out.println("Number of digits: " + count);
	  }
	}

