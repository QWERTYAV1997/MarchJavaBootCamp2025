package FunctionsConcept;

public class Students {
	
	public static void main(String[] args) {
		
		Students s1 = new Students();
//		int m2 = s1.getStudentMarks("ravi");
//		System.out.println("Final score is : " + m2);  //Bug also due to a student may get valid result as 0 
//		System.out.println("------------------------------------");
//		
		int m1 = s1.getStudentMarks("Naveen");
		System.out.println("Final score is : " + m1);
		System.out.println("------------------------------------");
	
		if (m1>=0) {
			System.out.println("Print the marksheet");
		}
		else {
			System.out.println("No need to Print the marksheet as students is not found");
		}
		
	}
	//AC : WAF - TO GET STUDENT MARKS ON BASIS ON STUDENT NAME
	//logic consider negative marking -1
	//FUNCTION :  getStudentMarks 
	//return marks (int):  >=0
		
	public int getStudentMarks(String studentName) {//one parameter 
		System.out.println("getting student marks :  "+studentName);
		
		int marks = -1;
		
		if (studentName.equals("vaibhav")) {
			int score = 90;
			int negmarks = -5;
			marks = score + negmarks;
		}		
		else if (studentName.equals("parul")) {
			int score = 80;
			int negmarks = -3;
			marks = score + negmarks;	
		}
		else if (studentName.equals("Abhishek")) {
			int score = 70;
			int negmarks = -70;
			marks = score + negmarks;	
		}	
		else {
			System.out.println("this student record not found :  " + studentName);
		}
		return marks;
	}

}
