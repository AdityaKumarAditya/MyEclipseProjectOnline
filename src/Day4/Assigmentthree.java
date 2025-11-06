package Day4;

import java.util.Scanner;

public class Assigmentthree {					//print weekday number using switch statement. 

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter week name");
		String week = sc.next();									//storing week name in week type string.
		
		switch(week.toLowerCase())									//adding condition to change from upper case to lower case.
		{
		case "monday": System.out.println("Week day 1"); break;			//printing weeknumber based on weekday
		case "tuesday": System.out.println("Week day 2"); break;
		case "wednesday": System.out.println("Week day 3"); break;
		default: System.out.println("Invalid");
		}
		
		sc.close();

	}

}
