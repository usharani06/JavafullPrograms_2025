package collections;

import java.util.HashMap;
import java.util.LinkedHashSet;

public class First_repeated_character {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s="ushsa";
		int count=0;
		
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		for(int i=0;i<=s.length()-1;i++)
		{
		 char c=s.charAt(i);
		 if(map.containsKey(c))
		 {
			System.out.println("First duplicate character is :" +c);			 
			 
		 }
		 else
		 {
			 
			map.put(c, count);
		 }
		
		}
		//System.out.println(map);
	}
}
	
	 


