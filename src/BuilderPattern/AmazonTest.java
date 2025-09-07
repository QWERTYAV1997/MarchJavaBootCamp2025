package BuilderPattern;

public class AmazonTest {

	public static void main(String[] args) {
		
		Shopping s = new Shopping();
		s.login("naveen@gmail.com", "nav@123")
	     .search("apple macbook")
	      .addToCart("macbookpro")
	       .makePayment("naveen@hdfc")
        	.generateOrder()
	         .logout();
		
		s.trackOrder(s.orderID);
		
		
		System.out.println("----------------");
		s.login("naveen@gmail.com", "nav@123")
	     .search("Tshirt",2000)
	      .addToCart("Nike shirt")
	         .logout();
	
		
		System.out.println("----------------");
		s.login("naveen@gmail.com", "nav@123")
	     .makePayment("1234 1234 1234 12345", 123)
	      .generateOrder()
	      .logout();
	     	
		System.out.println("----------------");
		s.login("naveen@gmail.com", "nav@123")
	         .logout();
		
		System.out.println("----------------");
		s.login("naveen@gmail.com", "nav@123");
		
		
	        
	
	
	
	
	
	
	
	
	
	
	}

}
