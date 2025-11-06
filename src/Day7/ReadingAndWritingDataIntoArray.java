package Day7;

import java.util.Arrays;
import java.util.Scanner;

public class ReadingAndWritingDataIntoArray {

	public static void main(String[] args) 
	{
		int a[] = new int[5];													//initilize the size of an array
		Scanner sc =  new Scanner(System.in);									//taking values form the user
		
		for(int i = 0; i<a.length; i++)											// running loop until the lenght of an array to capture the use input and store it in array
		{
				System.out.println("Enter a value for the position " +i+ ":"); // print message before entering the value
				a[i] = sc.nextInt();											//sorting the value in Array integer type
			
		}
		System.out.println("Printing Array values.....");						//once all values are stored print them using Arrays method.
		System.out.println(Arrays.toString(a));
		sc.close();
		}
}


//Assignment 
//-------------------
//Sorting values in array using different methods  // done



