package MethodCalling;

public class Employee {
	
	String name;
	int age;
	
	public void sendMail() 
	{
		System.out.println("send mail method");
	}
	
	public static void getMail(Employee e2) 
	{   //Employee type reference
		System.out.println("get mail method");//e2 = e1
		System.out.println(e2.name);
		System.out.println(e2.age);
		
		e2.sendMail();
		
		e2.name = "petr";
		e2.age = 30;
		
				
	}

	public static void main(String[] args) 
	{
		
		Employee e1 = new Employee(); 
		e1.name = "tom";
		e1.age = 20 ;
		
		Employee.getMail(e1);  //call by reference
		System.out.println(e1.name);
		System.out.println(e1.age);
	}

}
