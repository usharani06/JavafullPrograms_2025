package com.usha_triedpgms;

public class Rev_Three_Words {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String input = "i love java";
        
        // Split the string into words
        String[] words = input.split(" ");
        
        // Print words in reverse order
        for (int i = words.length - 1; i >= 0; i--) 
        {
            System.out.print(words[i]+" " );
            
        }
    }

	}


