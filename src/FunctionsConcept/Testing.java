package FunctionsConcept;

public class Testing {

	//Method overloading - Also called Compile time Poly+morphism 1st part 
	//1.multiple methods with same name and under same class
	//2.And with diff. no. of parameters
	//3.with the diff. sequence of parameters
	//4.return type does not matters  
	
	public void test() {//0 parameter
		System.out.println("test method");
	}
	
//	public int test() { 
//		return type does not matters  
//      1 parameters - Duplicate methods not allowed in java , but acceptable if parameters added
// 	    System.out.println("test method"+ a);
// 	   return 100;
//    }
	
	public void test(int a , String b) {  
	//2 parameters - Duplicate methods not allowed in java
		System.out.println("test method "+ a + b);
    }
	
	public void test(String b , int a) {  
	//2 parameters - Duplicate methods not allowed in java
		System.out.println("test method "+ a + b);
    }
	
	public void test(String a , String b) {  
	//2 parameters - Duplicate methods not allowed in java
		System.out.println("test method "+ a+b);
    }
	
	
	//Login
	public void login (String un , String pwd) {
		
	}
    public void login (String un , String pwd , int otp) {
		
	}
    public void login (String un , String pwd , String Socialmedia) {
	
    }
    //Interactions
    public void Interactions (String like , String superlike) {
		
	}
    public void Interactions (String like , String message , int superlike) {
		
	}
    public void Interactions (String like , String photocomment , String Superlike) {
	
    }
    //Payments
    public void Payments (String credit , String paypal) {
		
	}
    public void Payments (String upi , String netbank , int gpay) {
		
	}
    public void Payments (String paypal , String wallet , String phonepe) {
	
    }
    //Trip packages
    public void packages (int days , int nights) {
		
	}
    public void packages (int week , int days , int nights) {
		
    }
    //Ordering food , Ticket booking etc.
    
	public static void main(String[] args) {
		
		Testing t = new Testing();
        t.test();
        t.test(20,"maya");
        t.test("maya",20);
        t.test("maya","kaya");
   

	}

}
