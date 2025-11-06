package day3;

public class OperatorDemo {

	public static void main(String[] args) 
	{
																		//1) Arithmetic operators + - * / %
		
		int a=20, b=10;
		int result=a+b;
		
		System.out.println("Sum of a and b is:"+result);
		System.out.println("Sum of a and b is:"+(a+b));
		System.out.println("Diff of a and b is:"+(a-b));
		System.out.println("Multiplication of a and b is:"+(a*b));
		System.out.println("Division of a and b is:"+(a/b));
		System.out.println("Modular division of a and b is:"+(a%b));
		
		
																		//Relational Operators >, >=, <, <=, !=, ==
		//Always return a boolean value True/False
		
		System.out.println(a>b);   //True
		System.out.println(a<b);   //False
		System.out.println(a>=b);	//true
		System.out.println(a<=b);   //false
		System.out.println(a==b);   //false
		
		b=20;
		System.out.println("changed the value of be to 20:"+(a==b));		//true
		System.out.println(a!=b);   //false									//false
		
		boolean res=a>b;
		System.out.println(res);		//false
		
																		//Logical operators 
		boolean x=true;
		boolean y=false;
		System.out.println(x && y);  //false
		System.out.println(x || y);	// true
		System.out.println(!x);
		System.out.println(!y);
		
		boolean b1=10>20;
		System.out.println(b1); //false
		
		boolean b2=20>1;
		System.out.println(b2); //true
		
		System.out.println(b1 && b2); //false
		
		System.out.println((10<20) && (20>10));
		
																		//Increment and decrement operators ++ --
		
		
	}

}
