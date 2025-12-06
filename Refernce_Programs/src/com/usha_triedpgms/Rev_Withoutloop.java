package com.usha_triedpgms;

public class Rev_Withoutloop {

	public static void main(String[] args) 
	{

		// declaring variable
		
				System.out.println("Method 1");

		         String input = "Independent";

		         // creating StringBuilder object

		        StringBuilder stringBuildervarible = new StringBuilder();

		        // append a string into StringBuilder stringBuildervarible

		        //append is inbuilt method to append the data

		        stringBuildervarible.append(input);

		        // reverse is inbuilt method in StringBuilder to use reverse the string 

		        stringBuildervarible.reverse();

		        // print reversed String

		        System.out.println( "Reversed String  : " +stringBuildervarible);
		        
		        System.out.println("Method 2");
		        
		        String str = "String";

		        // conversion from String object to StringBuffer

		        StringBuffer rev = new StringBuffer(str);

		        // To reverse the string

		        rev.reverse();

		        System.out.println("Reversed String is :" +rev);

		    }

		

		}
