package com.durga.pattern;

public class Xabc {
	
	public static void abcX (int size)
	
	{
		//creating a counter for ASCII value "a" ie 97
		int asciiValue = 97;
		
		//the row initialization loop
		for(int i = 0 ; i < size ; i++)
		{
			// the column initialization loop
			for (int j = 0; j < size ; j++)
			{
				if( i == j || j == size - 1 - i)
				{
					/*
					 * To convert a number like 97 to letter  "a" we use, 
					 *  writing (char) right before the variable name.
					 */
					char letter = (char) asciiValue;
					
					System.out.print(letter);
					
					/* Increase the ASCII value by 1 so the NEXT letter is printed next time
                     *  97 becomes 98 ('b'), then 99 ('c'), and so on
                    */
					  
					asciiValue++;
				}
				else
				{
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		
		abcX(5);
	}

}
