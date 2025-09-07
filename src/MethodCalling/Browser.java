package MethodCalling;

public class Browser {
		
	//infinite calling of methods - 
	//stack over flow error --Execution happens always inside Stack memo
	public void m1() {
		int p = 20;
		System.out.println("m1 method");
		m2();
	}
	
    public void m2() {
    	String n = "test";
    	System.out.println("m2 method");
    	m3();
	}
    
    public void m3() {
    	System.out.println("m3 method");
    	//m1();
    }

	public static void main(String[] args) {
		
		int a = 10; //Local variable goes to Stack memo
		
		System.out.println("Main method");
		Browser obj = new Browser();
        obj.m1();
	}

}
