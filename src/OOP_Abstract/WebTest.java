package OOP_Abstract;

public class WebTest {
	
	//In java can not create object of Abstract class
	//In java can create constructor of Abstract class , and will be called  when you create object of child class
	//Parent class constructor called first than child class constructor 

	public static void main(String[] args) {
		
		System.out.println("--------------");
		
		LoginPage lp = new LoginPage(10,20);   //OBJECT OF CHILD CLASS 
        
		System.out.println("--------------");
		
		lp.title();
        lp.url();
        lp.displaylogo();
	    lp.defaulttime();
	    lp.dologin("admin", "admin123");
	    Page.footers();
	    
		System.out.println("--------------");
	    System.out.println(lp.price);
	    
	    
	    //top casting 
	    //child class object can be accessed by parent abstract class ref variable 
	    
	    Page p = new LoginPage();
	    p.defaulttime();
	    p.url();
	    p.defaulttime();
	    p.displaylogo();
	    p.title();
	    System.out.println(p.price);
	    
	    //down casting
	    //new page();NA  CAN NOT SAY AS ALL PAGES ARE LOGIN PAGE 				
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	}

}
