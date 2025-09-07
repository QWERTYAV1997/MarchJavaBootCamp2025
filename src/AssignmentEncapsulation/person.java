package AssignmentEncapsulation;

//Assignment-1 program 

public class person {
	
	private String name ;
	private int age ; 
	private String gender ; 
	
	public void printinfo() {
		
	System.out.println("name is " + name +" "+"& age is " + age + " " +"& gender is " + gender);
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}


	public static void main(String[] args) {
		
		
		person p = new person();
		p.setAge(20);
		p.setGender("male");
		p.setName("rahul");
		
		p.printinfo();
		
		
		
	}

}
