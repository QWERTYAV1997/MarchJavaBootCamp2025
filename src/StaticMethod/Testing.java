package StaticMethod;

public class Testing {
	
	//Static method can be Overloaded 
	public static void sendMail() {
		System.out.println("send mail");
	}
	
	public static void sendMail(String subject) {
		System.out.println("send mail:  "+subject);
	}
	
	public static void sendMail(String subject , String to) {
		System.out.println("send mail"+subject+to);
	}
	
	public static void sendMail(String subject , String to, String cc) {
		System.out.println("send mail");
	}

	public static void main(String[] args) {
		
		//Can i overlaod the main method ?
		
		
		Testing.sendMail();
		Testing.sendMail("Automation");
		
		
		
		

	}

}
