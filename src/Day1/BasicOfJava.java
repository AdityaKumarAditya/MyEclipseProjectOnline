package Day1;

public class BasicOfJava {
 
	public static void main(String[] args) {
        int age = 25;   // variable declaration
        float f2 = 2.1f;
           
        System.out.println("Age is " + age);
        System.out.println(f2);
        
        age=2;
        System.out.println(age);
	}
}



// Keywords- public, class, static, void, int
// Identifiers- Day1, BasicofJava, main, args, age, System, out, println
// literals:- 25, "Age is"
// operators: +, =
//Separator: {}, (), [], ;, .
//comments: //


/*  
Token in Java
	A token is a small unit which has predefined meaning in a java program. they are divided into several categories
	1. Keywords: they are predefined words in java which have set of meaning for complier, they can never be changed
				- there are more than 50 different types of keywords in java
				- they always start with small letters
				- class, public, void, static, if, else, int, return, for
				
	2. Identifiers: identifiers are defined by the user to store values, the value of an identifires can be changed
					- they can start with upper case or lower case
					- they should not start with numbers
					- character space is not allowed
					- they can be single word or multi-word
					- class name, variable, interface, package -- and many more are identifiers
					
	3. Literals: literals are values which we put in our programs as a data
				- they could be premitive or non-premitive type
				- premitive:- integer (25), character (A, B), Decimal (0.9, 34.5), Boolean (True, False)
				- Non-premitive :- String ("Aditya"), Object
				
	4. Operators:- +, -, %, /, =, ==
	5. Separator: {}, [], ()	
	6. Comments:- //		

*/