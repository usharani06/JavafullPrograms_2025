package collections;

import java.util.HashMap;
import java.util.Scanner;

public class Duplicate_word {

		public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the string :");
		String s=sc.nextLine();
		
		String[] words=s.toLowerCase().split("\\s+");
		//System.out.println("String is :" +s);
		HashMap<String, Integer> map= new HashMap<String, Integer>();
		for(String word:words)
		{
			//int count=0 ;
			if(map.containsKey(word))
			{
				
				int count=map.get(word);
				map.put(word, count+1);
				
			}
			else
			{
				map.put(word,1);
			}
		}
		System.out.println(map);
	}

}
