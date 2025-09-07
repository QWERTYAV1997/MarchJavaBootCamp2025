package MethodCalling;

public class Customers {
	
	String name;
	int age;
	
	public void sendMail() 
	{
		System.out.println("send mail");
		System.out.println(name);
		System.out.println(age);
	}
	
	public static void getMail() 
	
	{  
		System.out.println("get mail method");//e2 = e1
		Customers obj = new Customers();
		
		obj.name = "petr";
		obj.age = 30;
		obj.sendMail();
		
				
	}
	
	

	public static void main(String[] args) {
		
		Customers.getMail();
		
		
		
		

	}

}
