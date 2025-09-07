package FunctionsConcept;

public class User {

	public int getUserBillAmount(String userName) {
		System.out.println("getting bill amount for : "+userName);
		int amount = -1;
		
		if(userName.equals("tom")){
			//return 1000;
			amount = 100;
		}
		else if (userName.equals("sirsa")){
			//return 1200;
			amount = 1200;
		}
		else if (userName.equals("gaurav")){
			//return 700;
			amount = 1200;
	   }
		else {
			System.out.println("user not found : "+ userName);
			//return -1;   //Important aspect to consider a -1 in negative number to develop correct logic 
		}		
		return amount;
	   }
	
	public void click (String element) {
		System.out.println("click on element : "+ element);
	}
	
	public static void main(String[] args) {
		
		//Local variables should always be initialized with something
		User u1 = new User();
		int num = u1.getUserBillAmount("abhi");
		System.out.println(num);
		if (num<0) {
			System.out.println("no need to generate invoice" );
		}
		else {
			System.out.println("send invoice" );	
		}
		User u2 = new User();
		u2.click("Check for element");
		
		
	}

}
