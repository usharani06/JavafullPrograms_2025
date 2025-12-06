package com.usha_triedpgms;

import java.util.Arrays;
import java.util.HashSet;
import java.util.stream.Stream;

import javax.xml.transform.stream.StreamResult;

public class Two_String_duplicate {

		public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		String s1[]= {"mom","dad","papa","reshmi"};
		String s2[]= {"usha","ashu","papa","chandra"};
		String[] mergedArray = Stream.concat(Arrays.stream(s1), Arrays.stream(s2)).toArray(String[]::new);
        // Printing the merged array
        System.out.println("Merged Array using System.arraycopy: ");
        for (String element : mergedArray)
        {
            System.out.print(element + ",");
        
        }
       
		HashSet<String> map=new HashSet<String>();
		for (String f : element) 
		{
			if(map.add(f)==false)
			{
				System.out.println("Duplicate Value :"+f);
			}
		}
	}
        
	}

}
	
