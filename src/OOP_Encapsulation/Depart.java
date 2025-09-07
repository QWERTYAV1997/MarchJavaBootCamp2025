package OOP_Encapsulation;

public class Depart {

	public static void main(String[] args) {
		
//		Employee e1 = new Employee();
//	
//		e1.setName("Tommy");
//		e1.setAge(10);
//		e1.setSalary(23.44);
//		e1.setActive(true);
//		
//		System.out.println(e1.getName() + " " + e1.getSalary() + " " + e1.isActive() + " " + e1.getAge());
//		
		Employee e1 = new Employee("tom",20,20.33,true);  //POST
		
		//GET Call -- read
		System.out.println(e1.getName() + " " + e1.getSalary() + " " + e1.isActive() + " " + e1.getAge());

		//Setter helps in continuous updates -- PUT call
		e1.setAge(21);
		e1.setSalary(225.77);
		
		//GET Call -- read
		System.out.println(e1.getName() + " " + e1.getSalary() + " " + e1.isActive() + " " + e1.getAge());

		
		
	}

}
