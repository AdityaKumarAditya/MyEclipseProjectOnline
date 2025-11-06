package Day6;

import java.util.Arrays;
import java.util.Scanner;

public class PrintEvenAndOddNumberFromArray {

	public static void main(String[] args) 
	{
		int a[] = new int[5];
		Scanner sc = new Scanner(System.in);
		
		for(int i=0; i < a.length; i++)											// ned to use loop to take input from user for an array. 
		{
			System.out.println("Enter value of array element "+i+ ":");			// taking input from user and storing in array
			a[i] = sc.nextInt();
		}
		System.out.println("Entered array elements " +Arrays.toString(a));		//java function to print values of an array
		System.out.println("here are Even and odd number....");
	
		for(int x:a)
		{
			String result = (x%2==0)? "Even" : "Odd";				//Using ternary operator to check the condition.. could use if/else
			System.out.println("Number is "+x+ ": "+result);
				
		}
		sc.close();
	}

}


