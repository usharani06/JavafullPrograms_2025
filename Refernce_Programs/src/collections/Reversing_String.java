package collections;

import java.util.HashMap;

public class Reversing_String
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub

		        int[] arr = {10, 20, 30, 400, 50};
		        System.out.println("Reversing the array");
		        System.out.println("-------------------");

		      
		        HashMap<Integer, Integer> map = new HashMap<>();
		        for (int i = 0; i < arr.length; i++)
		        {
		            map.put(i, arr[i]);
		        }

		        System.out.print("Reversed: ");
		        for (int i = arr.length - 1; i >= 0; i--) 
		        {
		            System.out.print(map.get(i) + " ");
		        }
		    }
	}
