package collections;

import java.util.HashMap;

public class Duplicatestr_Using_hashmap {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String s[]= {"usha","papa","usha"};
		HashMap<String, Integer> map= new HashMap<String, Integer>();
		//String s=s.replaceAll("/s"," ").toLowerCase();
		for (int i=0;i<=s.length-1;i++)
			{
				String j=s[i];
				//int count=0;
				if(map.containsKey(j))
				{
					int count=map.get(j);
					map.put(j, count+1);
					
				}
					
				else 
				{
					map.put(j, 1);
					//System.out.println("No dulicate");
				}
			}
		System.out.println(map);
		

	}

}
