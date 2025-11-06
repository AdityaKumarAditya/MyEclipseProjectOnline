package day11;

public class ConstructorDemo {
	int x;
	int y;
	

		ConstructorDemo()					// default constructor
		{
			x = 10;
			y= 20;
		}
		
		
		ConstructorDemo(int a, int b)
		{
			x=a;
			y=b;
		}
		
		void sum()
		{
			System.out.println("Sum of 2 integers: " +(x+y));
		}
		

		public static void main(String[] args) 
		{
			//ConstructorDemo cd = new ConstructorDemo(50, 50);  -- O/P - 100 -- passing parameter so invoke parameterized constructor.
			ConstructorDemo cd = new ConstructorDemo();		//	 -- O/P - 30 -- no parameter passing so take the assigned value and invoke default constructor
			cd.sum();
		}

}
