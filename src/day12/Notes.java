 package day12;

public class Notes {

	public static void main(String[] args) 
	{
		/*
		 Polymorphism:	- Poly mean - many    &    Phism  mean form --- many forms  - so one thing can have many forms. 
		 				- through overloading we can achieve polymorphism
		 				- Polymorphism is applicable for methods (method overloading) and constructors (constructor overloading). 
		 
		 Overloading: 	- Means we can have multiple methods with the same name. 
		 				- but if we have with the same name, we will get an error
		 				- to achieve this we need to have different parameters; different name, different data types, number of parameters or order of parameters. 
		 					
		 					void m1()
		 					void m1()
		 					void m1()
		 					
		 				- There are 4 rules to follow  if method overloading or constructor overloading
		 					1. Method names should be same.
		 					2. Numbers of parameters should be different
		 					3. Data-types of parameters should be different.
		 					4. Order of parameters should be different. 
		 				
		 				
		 				- Why overloading is required?
		 					- to simplify the creation of methods... create one method name instead of different names and call them based on passing the parameters (different oder, diff data types, different variables)
		 					 
		 
		Encapsulation:	- Encapsulation meaning - Wrapping up of data and methods into single unit(class).
						- works as a security layer
						- Using encapsulation we can not directly access the variables using object of a class rather we access them using methods. 
						- we have to define variable as private in class. so outside class we cannot access them. only using method we can access them.
						
						- to set and get the values of variables we use method name Set and Get. 
						- to set the value of a variable we use method and call them setters.
						- to get the value of a variable we use method and call them getters.
		 				- for every variable there should be 2 methods (set & Get)
		 				- all variables should be private. 
		 				- Each variable will be called using separate method
		 				- Creating setter and getter for all the variable is a tedious task... so eclipse provide a shortcut.... go to Source -> Generate Setter & Getters.

		 
		 Is overloading main method possible?
		 yes - we can achieve this by passing different parameters. 
		 				
		 				- Why do we have parameters in main method - public static void main(String[] args) 	
		 				- because we can pass the argument to main method using command line interface and those arguments can be used within main method. 
		 				- should be string type array - can be passed multiple values. 
		 
		 
		 * 
		 * 
		 */

	}

}
