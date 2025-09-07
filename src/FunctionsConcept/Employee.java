package FunctionsConcept;

public class Employee {

          //MethodsFunctions : 
	     //Can't create method inside a method 
	     //Create method within the class
	
	//Non input no return :
	//1.name : test , no return : Void functions
	public void test() {
		System.out.println("Test method created ");		
	}
	
	//2.No input but some return type : string
	public String getTrainerName() {
		String name = "Naveen";
		System.out.println("Trainer name :  "+name);
		 	return name;		 	
	}
	
	//Return type of this Function is Int
	public int getMarks() {
		
		int a = 10;
		int b = 20;
		int c = 30;
		int fmarks = a+b+c;
		System.out.println("Getting final marks = "+ fmarks);
		return fmarks;
	}
	
	public boolean isElementExist() {
		System.out.println("checking ele exists");
		return false;
	}
	
	
	//3.Some input some returns: return type is int 
	public int add (int a , int b) {//a and b are parameters
		int sum  = a+b;
		System.out.println("Adding two numbers....." + sum);
		return sum;
	}
	
	//Main is a CALLER METHOD 
	public static void main(String[] args) {
		
		//Calling test method have to create object of this class
		//Follows sequential Order 
		System.out.println("main method called ");
		Employee e1 = new Employee();		
		e1.test();
		
		//Good approach using n: Press "Ctrl" to Hover over Function directly
		String n = e1.getTrainerName();   
		System.out.println(n);

		//Never use this approach
		System.out.println(e1.getTrainerName());
		
		int m = e1.getMarks();
		System.out.println(m);
		
		boolean flag = e1.isElementExist();
		if (flag) {
			System.out.println("click on it....Namaste.....");
		}
		else 
			{
				System.out.println("element not found.....");
			}
		
		int s1 = e1.add(10,20); //argument/values -->Call by Values method	
		System.out.println(s1);
		
		int s2 = e1.add(10,-20); //argument/values -->Call by Values method	
		System.out.println(s2);
		
		
		
	}

}
