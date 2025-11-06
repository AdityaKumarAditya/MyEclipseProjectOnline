package Day7;

import java.util.Scanner;

public class ElementSearchInArrayTakingIputFromUserForArray 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		boolean found = false;
		
																			//taking values from user for array
		int arr[] = new int[5];
		for (int i = 0; i <= arr.length-1; i++)
		{
			System.out.println("Enter the values of array "+ i + ":");
			arr[i] = sc.nextInt();
		}
																			// taking to be found value from user
		
		System.out.println("Enter the value to be found in array: ");
		int a = sc.nextInt();
		
																			//searching value through loop and comparing it
		for (int x=0; x < arr.length; x++)
		{
			if(arr[x] == a)
			{
				System.out.println("Matched at index: "+x);				//if found print and set found to true
				found = true;
				break;
			}
		}
		
		
		if (found == false)											//if found is still false then not matched													
		{
			System.out.println("Not matched");
		}
		
		
	sc.close();	
	}
	

}
