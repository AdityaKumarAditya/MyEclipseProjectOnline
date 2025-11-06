package Day4;

import java.util.Scanner;

public class EvenOROddNumber {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);       		 // Create Scanner object
		System.out.println("Please enter the number");	// Ask for the number
		
		int number = sc.nextInt();						//Read integer input and save it in number
		/*if(number%2 == 0)
		{
			System.out.println("Number is Even");
		}
		else
		{
			System.out.println("Number is odd");
		}
		*/
		
		String result= (number%2 == 0)? "Even number" : "Odd number";
		System.out.println(result);
		
		sc.close();									//close scanner

	}

}
