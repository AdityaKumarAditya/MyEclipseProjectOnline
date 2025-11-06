package day10;

/*
 * //Case 1 = global variables, main method static, display method has to be static, and global variables should also be static.
 
public class KlnowledgePurposeMethodCalling 
{
	 static int eid = 100;
	 static String ename = "Aditya";
	
	
	
	public static void display(int eid, String ename)		//method has to be defined static as the main method is static and we are not using object of a class. 
	{
		System.out.println("Class 1, case 1.......");
		System.out.println(eid);
		System.out.println(ename);
		
	}
	

	public static void main(String[] args) 
	{
	
		display(eid, ename);
		

	}
*/

/*
//Case 2 = local variables, main method static, display method has to be static, and local variables cannot be static.
	public class KlnowledgePurposeMethodCalling 
	{
		public static void display(int eid, String ename)		
		{
			System.out.println("Class 1, case 2.......");
			System.out.println(eid);
			System.out.println(ename);
		}
	
		public static void main(String[] args) 
		{
			int eid = 100;
			String ename = "Aditya";
			display(eid, ename);			// since variables are locally defined, we need to pass them while calling the function. 
		}
	
	}
*/

/*
//Case 3 = global variables, main method static, display method has to be static, and global variables should also be static along with class B method.
	public class KlnowledgePurposeMethodCalling 
	{
		static int eid = 100;
		static String ename = "Aditya";
		
		public static void display()		 
		{
			System.out.println("Class 1, case 3.......");
			System.out.println(eid);
			System.out.println(ename);
		}
	
		public static void main(String[] args) 
		{
			
			display();											//globadl variable no need to pass
			MethodClassCallingFunction.display2(eid, ename);	// varible of class A is being used in class B so we need to pass them
		}
	
	}

class MethodClassCallingFunction
{
	public static void display2(int eid, String ename)
		{
			System.out.println("Class 2, case 3.......");
			System.out.println(eid);
			System.out.println(ename);
		
		}
}
*/

//Case 4 = local variables, main method static, display method has to be static, and global variables should also be static.
	public class KlnowledgePurposeMethodCalling 
	{
		public static void display(int eid, String ename)		 
		{
			System.out.println("Class 1, case 4.......");
			System.out.println(eid);
			System.out.println(ename);
		}
	
		public static void main(String[] args) 
		{
			int eid = 100;
			String ename = "Aditya";
			display(eid, ename);											//local - need to pass
			MethodClassCallingFunction.display2(eid, ename);	// varible of class A is being used in class B so we need to pass them
		}
	
	}

class MethodClassCallingFunction
{
	public static void display2(int eid, String ename)
		{
			System.out.println("Class 2, case 4.......");
			System.out.println(eid);
			System.out.println(ename);
		
		}
}




