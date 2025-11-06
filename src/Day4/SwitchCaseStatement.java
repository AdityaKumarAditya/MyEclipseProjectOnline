package Day4;

import java.util.Scanner;

public class SwitchCaseStatement {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your number");
		
		int weekno = sc.nextInt();
		switch (weekno)
		{
			case 1: System.out.println("Sunday"); break;  //break is required; if it;s not there it will execute the nexr statement as well. 
			case 2: System.out.println("Monday"); break;
			case 3: System.out.println("Tuesday"); break;
			default: System.out.println("Invalid"); 		// no break for default because this is the last statement and it will break
			
		}
		sc.close();
		
	}

}
