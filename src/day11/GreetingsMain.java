package day11;

public class GreetingsMain {

	public static void main(String[] args) 
	{
		// No parameters No return
		Greetings gr = new Greetings();
		gr.m1();
		
		
		// No parameters Return values
		String s = gr.m2();
		System.out.println(s);

		
		//Take Parameters no return values
		gr.m3("Aditya");
		
		
		//Take Parameters, Return values
		String na = gr.m4("Dumpy");
		System.out.println("Guten Tag " +na);
		
	}

}
