package OOP_Encapsulation;

//pojo class -- plain old java object
public class Employee {
	
	//private class variables:
	private String name;
	private int age; 
	private double salary; 
	private boolean isActive;
	
	//public constructor works like setter but not good for manipulations in data
	public Employee(String name, int age, double salary, boolean isActive) {

		this.name = name;
		this.age = age;
		this.salary = salary;
		this.isActive = isActive;
	}
	//Constructors works for initial values 
	//public getters/setters: 
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {

		return age;
	}

	public void setAge(int age) {
		if (age >=18) {
			this.age = age;
		}
		else {
			System.out.println("age can not be less than 18");
		};
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

//	public static void main(String[] args) {
//	
//		Employee e1 = new Employee();
//		e1.name = "tom";
//		
		
	//}

}
