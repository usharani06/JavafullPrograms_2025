package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public class Using_all_Collections {

	public static void main(String[] args)
	{
		System.out.println("-----------------------------");
		System.out.println("Hash Map");
		System.out.println("-----------------------------");
		// TODO Auto-generated method stub
		// HashMap<String, int[]> map = new HashMap<>();
		   HashMap<String, Integer> map = new HashMap<>();
		   map.put("A", 3);
	       map.put("B", 6);

	       // Add arrays
	       //  map.put("A", new int[]{1, 2, 3});
	       //map.put("B", new int[]{4, 5, 6});

	        // Print arrays
	       for (Entry<String, Integer> entry : map.entrySet()) 
	       {
	    	    System.out.println(entry.getKey() + " -> " + entry.getValue());
	            //System.out.println(key + " -> " + Arrays.toString(map.get(key)));
	              
	        }
	       System.out.println("------------------------");
	       System.out.println("List Map");
	       System.out.println("-------------------------");
	       List<Integer> l= new ArrayList<Integer>();
	       
	      
	    		   //l.add(1);
	               //l.add(3);
	       for(int i=0;i<=map.size()-1;i++)
	       {
	    	   System.out.println(l.get(i));
	       }
	       
	       System.out.println("------------------------");
	       System.out.println("set Map");
	       System.out.println("-------------------------");
	       
	       

	}

}
