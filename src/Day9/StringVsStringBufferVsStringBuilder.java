package Day9;

public class StringVsStringBufferVsStringBuilder {

	public static void main(String[] args) {
		//String - immutable
		
		String s = "Welcome";		// O/p - Welcome - value is not changed - immutable
		s.concat("to java");
		System.out.println(s);

		
		//StringBuffer  - mutable
		
		StringBuffer sbr = new StringBuffer("Welcome");     // o/p- Welcometo java - value changed - mutable.
		sbr.append("to java");								// append works as concatenate
		System.out.println(sbr);
		
		
		// StringBuilder  - mutable
		
		StringBuilder sbd = new StringBuilder("Welcome");    // o/p- Welcometo selenium - value changed - mutable.
		sbd.append("to selenium");							// append works as concatenate
		System.out.println(sbd);
		
		}

}
