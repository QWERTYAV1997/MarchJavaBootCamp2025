package AccModi2;

import AccessModifier.Car;

public class Audi extends Car {
	
	//Audi is child of Car

	public static void main(String[] args) {
		
		Audi au = new Audi();
		au.model = "ABC";
		au.name  = "PQR";
		
		au.test1();
		au.test3();
		
		
		
		
		
		

	}

}
