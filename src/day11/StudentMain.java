package day11;

public class StudentMain {

	public static void main(String[] args) {
		
		//Approach 1
		//Using object reference variable of a class.
		//Strudent stu = new Strudent();
		/*stu.sid = 100;							// storing data through variables.  
		stu.sname = "Adi";
		stu.grade = 'A';
		stu.printStudentData();
		*/
		
		//Approach 2
		//Using method we can store and pass the data
		//stu.setStudentData(12, "Adi", 'B');  // passing data here to method
		//stu.printStudentData();
		
		
		
		//Approach 3   - most preferred when just to assign the data not to perform any task.
		//Using constructor. 
		Strudent stu = new Strudent(10, "Adi", 'A');
		stu.printStudentData();
	}

}
