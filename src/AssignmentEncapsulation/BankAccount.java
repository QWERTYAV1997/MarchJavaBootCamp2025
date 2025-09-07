package AssignmentEncapsulation;

public class BankAccount {
	
	private String accountNumber;
	double balance;
	String owner;
	
	public void deposit(double d) {
		d = d+balance;
		System.out.println("Deposit final value is :"+d);
	}

	public void withdraw(double w) {
		w = w-balance;
		System.out.println("withdrawl final value is :"+w);
	}
	
	public void printStatement() {
		System.out.println("acount no. :"+" " +accountNumber+"Owner is :"+ " " + owner + " " + balance );
	}
	
	
	
	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}


	public static void main(String[] args) {
		
		BankAccount ba = new BankAccount();
		ba.setAccountNumber("78976788687");
		ba.setBalance(45);
		ba.setOwner("Raj");
		
		ba.deposit(90);
		ba.withdraw(100);
		ba.printStatement();

	}

//    Questions Pending :-
	
//	  What is encapsulation and how does it relate to object-oriented programming?
//    Why is it important to use getter and setter methods instead of accessing attributes directly?
//    How can encapsulation improve the security and reliability of a program?
//    What is the difference between a private attribute and a public attribute?
//    How does encapsulation help with code maintainability and scalability?
//	  How can encapsulation be used to hide implementation details from user of a class?
//	  What are the benefits of using private attributes in a class?
//	  What is the difference between a getter method and a setter method?
//	  How can encapsulation improve the readability of code?
	
	
}
