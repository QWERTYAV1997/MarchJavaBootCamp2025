package MethodCalling;

public class Testing {
	
	public void m1(Testing g1) {
		System.out.println("m1 method");
		Testing.t1(g1);            //g1 points  = obj
	}
	
	public void m2() {
		System.out.println("m2 method");		
	}                               
	
	public void m3() {
		System.out.println("m3 method");
	}
	
	public static void t1(Testing p1) {
		System.out.println("t1 method");
		Testing.t2(p1);           //p1=g1
	}
	
	public static void t2(Testing ob) {  
		                          //OB points to null 
		System.out.println("t2 method");
	    ob.m3();                  //ob = p1
	}
	
	public static void t3() {
		System.out.println("t3 method");	
	}

	public static void main(String[] args) {
		
		Testing obj = new Testing(); 
		                           //obj is a reference 
		                          //call by reference 
		obj.m1(obj);		     //given to g1
	}

}
     //Interviewer questions ;
    //static >> static : no object creation , call by name directly
    //Non S to Non s : direct calling
    //NS >> S : no object creation , call by name directly
    //S >> to Non static : Use call by reference




















