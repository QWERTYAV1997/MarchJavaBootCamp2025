package ExceptionHandling;

public class Student {
	
	public static int getMarks(String name) {
		int marks = -1;
		
		if(name.equals("tom")) {
			return 90;
		}
		else if (name.equals("peter")) {
			return 95;
		}
		else if (name.equals("Lisa")) {
			return 8;
		}
		else  {
			System.out.println("student not found");
			throw new MyException("===student not found===");
		    //return -1;
			//after throw not return anything al
		}
	    
	
	}
	

	public static void main(String[] args) {
		
		int m1 = getMarks("radha");
		System.out.println(m1);
		
		if(m1>=0) {
			System.out.println("print the marksheet");
		}
		System.out.println("enter your URL");
		
		
		
		
		

	}

}
