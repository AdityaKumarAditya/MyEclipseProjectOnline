package Day9;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) {
															//String is Mutable - values can change as a below example code
			int a[] = {10,50,60,30,70,80};
			System.out.println(Arrays.toString(a));
			Arrays.sort(a);										//sort is able to change the array values that is why it is mutable. 
			System.out.println(Arrays.toString(a));
		
		
															// Immutable - values which cannot be changed
			String s = new String("Welcome ");					//output - Welcome
			System.out.println(s); 							// stringBuffer & StringBuilder are immutable objects
			
			s.concat("to java");
			System.out.println(s);  							//output - Welcome ----value of s is not changed that is why it is immutable
		
			String concatenatdString = s.concat("to java");
			System.out.println(concatenatdString);          	// to change the value we need another variable. 

	}

}
