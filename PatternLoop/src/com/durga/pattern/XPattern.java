package com.durga.pattern;

public class XPattern {
	
	public static void printX (int size) 
	
	{
		// the row loop
		for( int i = 0 ; i < size ; i++)
		{
			// the column loop
			for(int j = 0; j < size; j++ )
			{
				if( i==j || j == size - 1 -i)
				{
					System.out.print("X");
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
		
		printX(5);
	}
}
