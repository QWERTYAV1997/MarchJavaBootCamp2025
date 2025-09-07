package BuilderPattern;

public class Shopping {
	
	public int orderID ;
	
	public Shopping login() {            //Return type shopping 
		System.out.println("App login");
		return this;
	}
	
	public Shopping login(String un, String pwd ) {
		System.out.println("login with creds : " + un + " : " + pwd);
		return this;
	}
	
	public Shopping search(String productName) {
		System.out.println("search with a product name... : " + productName );
		return this;
	}
	
	public Shopping search(String productName , int Price) {
		System.out.println("search with a product name... : " + productName + "and price" + " " + Price );
		return this; 
		//for new shopping unnecessary objects will be created hence return current class object with this keyword
	}
	
	public Shopping addToCart(String productName) {
		System.out.println("adding to cart... : " + productName);
		return this;
	}

	public Shopping makePayment(String upi) {
		System.out.println("make a payment via... : " + " " + upi );
		return this;
	}
	
	public Shopping makePayment(String cc , int cvv) {
		System.out.println("make a payment via... : " + cc + ":" + cvv );
		return this;
	}
	
	public Shopping generateOrder() {
		orderID = 12345;
		System.out.println("your Order ID is : " + 12345 );
		return this;
	}
	
	public Shopping logout() {
		System.out.println("logout from application");
		return this;
	}
	
	public void trackOrder(int orderID ) {
		System.out.println("Order id trackeing : " + orderID);
	}
	
	
}
