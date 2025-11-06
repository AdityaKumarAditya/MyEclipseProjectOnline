package Day8;

import java.util.Arrays;

public class StringMethod {

	public static void main(String[] args) {
		String s = "AdityaKumar";
	//	String s = new String ("AdityaKumar");  		//different ways to define string - here we are creating an object of string which is s and storing AdityaKumar in that. 
		
		//int l = s.length();							//store the lenght in l integer type
		System.out.println(s.length());					//11
		System.out.println("AdityaKumar".length());		// 11
		
		
		
		// Joining Strings with concat()  -- concat can join strings only two.
		String s1 = "Welcome";
		String s2 = "To Java";
		String s3 = "Automation";
		
		System.out.println(s1 + s2);					// O/P - WelcomeTo Java
		System.out.println(s1.concat(s2));				// o/p - WelcomeTo Java     - concat can join only 2 string.
		
		System.out.println(s1 + s2 + s3);				//WelcomeTo JavaAutomation
		System.out.println(s1.concat(s2).concat(s3));   // WelcomeTo JavaAutomation
		System.out.println(s1.concat(s2+s3));			// WelcomeTo JavaAutomation
		
		
		
		
		// concat with values of variable instead of variable
		
		System.out.println("Welcome"+"to Java");			// Welcometo Java
		System.out.println("Welcome".concat("To Java").concat("Automation"));   // WelcomeTo JavaAutomation

		
		
		
		// Trim - to remove the space before and after a string
		
		String s4 = "   Welcome   ";
		System.out.println("Before triming " +s4.length());
		System.out.println(s4.trim());
		System.out.println("After triming " +s4.trim().length());
		
		
		
		//charAt() -  return a character from a string based on index
		
		String s5 = "Aditya";
		System.out.println(s5.charAt(3));   							// return t from aditya
		
		
		
		
		//contains - check if string is part of the main string - Welcome - check Wel is part of Welcome. 
		
		String s6 = "Germany Berlin";
		String s7 = "Ber";											//case sensitive
		System.out.println(s6.contains(s7));  						//True
		System.out.println(s6.contains("adi"));						//false
		
		
		
		// equals() and equalsIgnoreCase() - compare the strings
		
		String s8 = "Libauer";
		String s9 = "libauer";
		System.out.println(s8.equalsIgnoreCase(s9)); 			//true			// ignore case sensitive
		System.out.println(s8.equals(s9));						//false			// just compare do not ignore case
		System.out.println(s8 == s9);							//false
		System.out.println(s8.equals("libauer"));				// false
		
		
		
		//replace() - replace single or multiple (sequesnce) of characters in a string
		
		String s10 = "Welcome to java selenium course with selenium postman and restassured api selenium testing";
		System.out.println(s10.replace('e', 'E'));				//replaing small e to E	- WElcomE to java sElEnium coursE with sElEnium postman and rEstassurEd api sElEnium tEsting
		System.out.println(s10.replace("selenium", "SELENIUM"));	// Welcome to java SELENIUM course with SELENIUM postman and restassured api SELENIUM testing
		System.out.println(s10.replace("selenium", "Playwright"));	//replace complete string to Playwright
		
		
		//substring() - extract sub string from the main string - starting index is 0 and ending index is +1
		String s11 = "Aditya Kumar";
		System.out.println(s11.substring(0, 4));			//Adit	- 0 starting string, ending string+1 = 4 as index starts with 0 
		System.out.println(s11.substring(3, 9));			//tya Ku

		
		
		//toUpperCase() and toLowerCase()
		
		String s12 = "karma";
		String s13 = "ADITYA";
		System.out.println(s12.toUpperCase());
		System.out.println(s13.toLowerCase());
		
		
		
		
		//split() - split the string into multiple parts based on delimeter(@, .,  ,), return the same values if changed in the future.
		// cannot use *, ^, &, % (), -      ==cannot use as delimeter. 
		
		String s14 = "Username@gmail.com";
		String a[] = s14.split("@");				// split the string based on delimeter which is @ and it requires array to store the values as there are now 2 values. 
		System.out.println(a[0]);					// Username - print value stored in a[0]
		System.out.println(a[1]);					// gmail.com - print a[1] 
		System.out.println(Arrays.toString(a));		// print complete string.
		
		
		
		//Ex1 - print 121314
		
		String s15 = "$12,13,14";						
		System.out.println(s15.replace("$", ""));		//remove $ with blank  - O/P - 12,13,14
		System.out.println(s15.replace("$", "").replace(",", ""));			// replace , with nothing     - 121314 
		
		
		// Ex2 - 
		String s16 = "abc,123@xyz";
		String arr1[] = s16.split(",");
		System.out.println(Arrays.toString(arr1)); 		// output - [abc, 123@xyz]
		
		String arr2[] = arr1[1].split("@");
		System.out.println(Arrays.toString(arr2));		// output - [123, xyz]
		
		System.out.println(arr1[0]);			//abe
		System.out.println(arr2[0]);			//123
		System.out.println(arr2[1]);			//xyz
		
		
		String s17 = "abc 123 xyz";
		String arr3[] = s17.split(" ");
		System.out.println(Arrays.toString(arr3)); 		//[abc, 123,xyz]
		
		
	
		
		//Ex 3-
		String name = "Aditya Kumar";
		System.out.println(name.contains("Aditya"));		// true
		System.out.println(name.contains("aditya"));		//false - case senstitive
		
		
		System.out.println(name.replace('A', 'a').contains("aditya"));		//true - changed A to lower case a
		System.out.println(name.toLowerCase().contains("aditya"));			// true - changed all to lower case.
		
		
		
		
	}

}
