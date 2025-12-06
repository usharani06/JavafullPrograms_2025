package collections;

import java.util.HashMap;

public class Duplicatechar_using_Hashmap {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s="usharani";
		HashMap <Character,Integer> map = new HashMap<>();
		for(int i=0;i<=s.length()-1;i++)
		{
			char c=s.charAt(i);
			if(map.containsKey(c))
			{
				int count=map.get(c);
				//a-1 already one so if it comes again into the map 
				map.put(c, count+1);
				
			}
			else
			{
				map.put(c,1);
			}
		}
		System.out.println(map);

	}

}
