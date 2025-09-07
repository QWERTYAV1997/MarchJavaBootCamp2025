package AccessModifier;

public class Car {

	//access modifiers can be applied on any data members of class
	//data members  = var+methods
	
	public String name;
	private int price;
	protected String model ;
    String LicNumber;
    
    void test() {
    	System.out.println("test access");
    }
    
    public void test1() {
    	System.out.println("test1 access");
    }
    
    private void test2() {
    	System.out.println("test2 access");
    }
	
    protected void test3() {
    	System.out.println("test3 access");
    }
    
    
	public static void main(String[] args) {
		
		Car c = new Car();
		c.name = "BMW";
		c.price = 30;
		c.model = "ABC";
		c.LicNumber = "1234";
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
