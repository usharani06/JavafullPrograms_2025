package collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class Map {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
				String s = "ushaua";
				//char [] ch = s.toCharArray();
				Set<Character> ss = new LinkedHashSet<Character>();
				
				for(int i=0;i<=s.length()-1;i++) 
				{ 
					char c=s.charAt(i);
					if(ss.add(c) == false)
					{
						System.out.println(c);
					}
				}
				
			/*	Iterator<Character> iterator = ss.iterator();
				
				while (iterator.hasNext()) 
				{
					System.out.println(iterator.next());
				} */
				

			}

		

	}



