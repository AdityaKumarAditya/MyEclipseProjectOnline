package day12;

public class OverloadingMainMethod 
{
	
	// overloading main method is possible by passing different parameters.

	void main(int x)												// here in main method passing integer type parameter
	{
		System.out.println(x);
	}
	
	void main (String y)											// here in main method passing String type parameter
	{
		System.out.println(y);
	}
	
	static void main(int a, int b)
	{
		System.out.println(a+b);
	}
	
							// here in main method we have an argument name args which is String type array. 
	{
		OverloadingMainMethod O = new OverloadingMainMethod();		// since these methods are void type-- we need to create an object of a class to access them
		O.main(12);
		O.main("Aditya");
		main(10, 10);												// No need to use object to call this method as this is static type method. 
	}

}
