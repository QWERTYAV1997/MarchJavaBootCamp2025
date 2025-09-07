package ClassConcepts;

public class Employee {

	//Class variables // Class templates 
	String name;
	String desig;
	int id ;
	String dept;
	boolean iSpermanent;
	
	    public static void main(String[] args) {	
		// class --blueprint , template or category for all objects
        // human --name , age etc.
		// Object is physical Entity 		
		//Create the object : using new keyword
		
		Employee obj = new Employee();  //HOW TO WRITE OBJECT
		//Employee -- Class
		//Object -- Object reference variable ; type of the Object : Employee
		//new Employee(); --> object --RHS
		
		System.out.println(obj.name);
		System.out.println(obj.id);
		System.out.println(obj.iSpermanent);
		System.out.println(obj.dept);
		System.out.println(obj.desig);
		
		System.out.println("-------------------------");
		
		obj.name = "tom";
		obj.desig = "Manager";
		obj.id = 100;
		obj.dept = "Admin";
		obj.iSpermanent = true;
		
		System.out.println(obj.name);
		System.out.println(obj.id);
		System.out.println(obj.iSpermanent);
		System.out.println(obj.dept);
		System.out.println(obj.desig);
		
		obj = null;
		System.out.println(obj.name);
		
		System.out.println("-------------------------");
		
		Employee e1 = new Employee();  //Object created as (new employee)
		e1.name = "pooja";
		e1.desig = "SDET";
		e1.iSpermanent = false;
		
		System.out.println(e1.name);
		System.out.println(e1.iSpermanent);
		System.out.println(e1.desig);
			
		//NOT A GOOD WAY -- OBJECT W/O REFERENCE NAME
		
		new Employee().name = "Peter";
		new Employee().id = 500;
		
//bad way of writing code 
		
//		Employee e2 = new Employee();
//		//e2 = null;
//		e2.name = "Abhi";  //null pointer exception
//		e2.id = 400;
//		System.out.println(e2.name);	
//		System.gc(); 
		
		Employee e3 = new Employee();
		e3 = null;
		e3 = new Employee();
		
//-------------->>Famous Interview question
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
