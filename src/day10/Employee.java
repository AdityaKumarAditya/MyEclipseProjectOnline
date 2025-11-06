package day10;

public class Employee {
	
	//variables - global variables
	 int eid;
	 String ename;
	 String job;
	 int sal;
	 
	//Method 1
	void display()
	{
		System.out.println("Method display() from employee class....");
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(job);
		System.out.println(sal);
	}								
	
	//we need to create an object of a class when method is not static and if do not want to initilize my variables as static
	
}

