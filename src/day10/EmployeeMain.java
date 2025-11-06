package day10;

public class EmployeeMain 
{
	public static void main(String[] args) 
	{
		Employee emp1 = new Employee();			// Created Object of a Employee class
		emp1.eid = 101;							// emp1 object will take reference of global variable and assign them data. 
		emp1.ename = "Aditya";
		emp1.job = "Manager";
		emp1.sal = 50000;
		emp1.display();
		
		  
		Employee2 emp2 = new Employee2();    // Created Object of a MethodClass2
		emp2.age = 20;
		emp2.ename = "Dumpy";
		emp2.display2();
	}
}