package Day7;

import java.util.Arrays;

public class SortingElementsInArray 
{

	public static void main(String[] args) 
	{
		int a[] = {10, 30, 40, 20, 60};
		System.out.println("Before sorting....");
		
		System.out.println(Arrays.toString(a));						//Arrays is a package/class which has predefined functionality in java
		Arrays.sort(a);												// here we are sorting an array 
		
		System.out.println("After sorting..." +Arrays.toString(a));	// here we are printing the sorted values of an array
		System.out.println();
		
				

	}

}
