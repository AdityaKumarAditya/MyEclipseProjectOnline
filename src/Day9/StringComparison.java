package Day9;

public class StringComparison {

	public static void main(String[] args) {
		
		//Case 1
		System.out.println("Case 1............");
		//  difference between == and equals() method
		String s1 = "Welcome";
		String s2 = "Welcome";
		
		System.out.println(s1 == s2);		//true -  when declaring variable like this there is no difference. both return same value
		System.out.println(s1.equals(s2));	//true 
		
		
		//Case 2
		System.out.println("Case 2............");
		String s3 = new String("Welcome");	// whenever defined variable with new it creates an object and save value in the object
		String s4 = new String("Welcome");
		System.out.println(s3);
		System.out.println(s4);
		
		System.out.println(s2 == s3);		// false  == used to compare the objects not the value.... so objects are different here. 
		System.out.println(s2.equals(s3));	// true   equals method used to compare the value of objects.... values are same so it's true
		
		// == compare objects  WHEREAS  equals () compare the values of object. 
		
		
		//Case 3
		System.out.println("Case 3............");
		String s5 = "abe";
		String s6 = new String("abe");
		System.out.println(s5 == s6);		 // False --- s5 is a variable
		System.out.println(s5.equals(s6));	// True --- s6 is a variable so it's true
		
		
		//Case 4
		System.out.println("Case 4............");
		String s7 = "abe";
		String s8 = new String("abe");
		String s9 = s8;
		
		System.out.println(s7 == s8);			// false
		System.out.println(s7.equals(s8));		// true
		
		System.out.println(s8 == s9);			// true -- bcoz s9 is referring to the same object so true
		System.out.println(s8.equals(s9));		// true	-- as the object is same, values will be same as well so true
		
		System.out.println(s7 == s9);			// false  - bcoz objects are different
		System.out.println(s7.equals(s9));		// true  -- values of objects are same. 
		
		
		
		
		
		/* difference between 
			String s =  "Welcome";				// it creates a variable s and store the value in the variable.
				&
			String s = new String("Welcome");	// it creates an object of string and name is s.. save value in s. 
		*/
		
		
		/* Assignment
		 * 1. check if the string is palindrom or not idi - reverse - idi, MADAM
		 * 2. remove junk or special characters in a string. Wel^&*come - remove - Welcome
		 * 3. how to remove spaces from the string - W e l c o m e - remove - Welcome
		 * 4. count occurance of a character in a string - aabcaadceefsaddd - count a - how many times. 
		 * 5. count number of words in a string - Welcome to jave Selenium - 4 words. 
		 */

	}

}
