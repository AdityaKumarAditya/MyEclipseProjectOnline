package day12;

public class AdderMain {

	public static void main(String[] args) 
	{
		Adder am = new Adder();					//calling each constructor
			  am.sum();				//1
			  am.sum(10, 20);		//2
			  am.sum(20, 20.5);		//3
			  am.sum(20.6, 10);		//4
			  am.sum(1, 2, 3);		//5
			
	}

}
