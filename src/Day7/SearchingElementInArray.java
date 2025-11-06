package Day7;

import java.util.Scanner;

public class SearchingElementInArray {

	public static void main(String[] args) 
	{
		System.out.println("Enter value to be searched in array = ");
		Scanner sc =  new Scanner(System.in);							//Taking input from user
		
		int a = sc.nextInt();											//storing it in int variable a
		int b[][] = { {100,200}, {300,400}, {500,600}}; 				//2D array
		boolean status = false; 									//by default false - not found | true = found
		
		for(int r=0; r<=b.length-1; r++)						//loop through rows
		{
			for (int c = 0; c<=b[r].length-1; c++)				//loop through column
			{
				if(b[r][c] == a)								// condition to check is both are equal 
				{
					System.out.println("Matched");				// print match if equal
					status = true;								//change the status value to true
					break;										//break the loop to close the program
				}
			}
		}
			if(status == false)								//if not match, status value is still false						
			{
				System.out.println("Not matched");			// print not matched
			}
		sc.close();											//close scanner
		
		
		/*	for (int arr[]:b) 	
		{
			for(int x:arr)
			{
				if(x == a)
				{
					System.out.println("Matched");				// print match if equal
					status = true;								//change the status value to true
					break;	
				}
			}
		}
	*/
		
		
		
		}
		
}



