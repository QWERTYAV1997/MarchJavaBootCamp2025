package TestingKeyword;

public class BMW extends Car{

	int speed = 200;
	
	public  BMW() {
		super();
		System.out.println("BMW--default const......");

	}
	
	public  BMW(int a ) {
                 
		          //super class constructor keyword : If written than goes to parent class constructor..
		          //Super keyword used to call parent class constructor from child class constructor.
		          //This keyword used to call current class constructor	
		          //This and Super keyword will always be the first statements to write..
		          //This keyword used to initialize class variable
		          //A method can return this keyword.....
		
		super(a);
		System.out.println("BMW--param const......" + a);

	}
	
	public  BMW(int a , int b ) {
		super(100);
		System.out.println("BMW--two param const......" + (a+b));

	}
	
	public  void getFinalSpeed() 
	{	
		System.out.println(speed);
		int carSpeed = super.speed;
		System.out.println("car --> speed : " + carSpeed);		
	}
	
	@Override
	public  void start() {
		super.start();
		System.out.println("BMW--start");
	}
	
	public  void display() {
		System.out.println(super.speed);
		System.out.println(speed);
		super.start(); //car start called
		stop(); //since no stop method in child class therefore parent class Stop called
		start(); //BMW start called
		System.out.println(super.speed);
		super.start(); 
	}
	
	

}
