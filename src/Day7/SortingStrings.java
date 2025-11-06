package Day7;

import java.util.Arrays;

public class SortingStrings {

	public static void main(String[] args) 
	{
		String s[] = {"Adu", "Adi", "Rah", "Bad", "Carl", "Yogita", "Sumit", "Sand"};
		System.out.println("Before sotring ...."+ Arrays.toString(s));
				
		Arrays.sort(s);
		System.out.println("Aftersorting...."+ Arrays.toString(s));

	}

}
