package ClassConcepts;

public class User {

	String name;
	int age;
	String city;
	
	public static void main(String[] args) {
		
		User u1 = new User();
		u1.city = "Pune";
		u1.age = 30;
		u1.name = "Raj";

		User u2 = new User();
		u2.city = "bihar";
		u2.age = 40;
		u2.name = "Rahul";
		
		User u3 = new User();
		u3.city = "uk";
		u3.age = 60;
		u3.name = "Ravi";
		
		User u4 = new User();
		u4.city = "delhi";
		u4.age = 80;
		u4.name = "Roy";		
		
//		System.out.println(u1.name + " " + u1.age + " " + u1.city);
//		System.out.println(u2.name + " " + u2.age + " " + u2.city);
//		System.out.println(u3.name + " " + u3.age + " " + u3.city);
//		System.out.println(u4.name + " " + u4.age + " " + u4.city);
//		
//		System.out.println("--------------------");
//		
//		u1=u2;
//		System.out.println(u1.name + " " + u1.age + " " + u1.city);
//		System.out.println(u2.name + " " + u2.age + " " + u2.city);
//		System.out.println(u3.name + " " + u3.age + " " + u3.city);
//		System.out.println(u4.name + " " + u4.age + " " + u4.city);
//		
//		u2=u3;
//		System.out.println("--------------------");
//		
//		System.out.println(u1.name + " " + u1.age + " " + u1.city);
//		System.out.println(u2.name + " " + u2.age + " " + u2.city);
//		System.out.println(u3.name + " " + u3.age + " " + u3.city);
//		System.out.println(u4.name + " " + u4.age + " " + u4.city);
//		
//		u3=u4;
//		System.out.println("--------------------");
//		
//		System.out.println(u1.name + " " + u1.age + " " + u1.city);
//		System.out.println(u2.name + " " + u2.age + " " + u2.city);
//		System.out.println(u3.name + " " + u3.age + " " + u3.city);
//		System.out.println(u4.name + " " + u4.age + " " + u4.city);
		
		u1=u2=u3=u4;  //FOR SUCH EXPRESSION Start U3=U4 And go reverse
		System.out.println("--------------------");
		
		System.out.println(u1.name + " " + u1.age + " " + u1.city);
		System.out.println(u2.name + " " + u2.age + " " + u2.city);
		System.out.println(u3.name + " " + u3.age + " " + u3.city);
		System.out.println(u4.name + " " + u4.age + " " + u4.city);
			
	}
}
