package busbookingproject;

public class User {
	String name;
	int age;
	char gen;
	long phon;
	String bording;
	String dest;
	String email;

	public User() {

	}

	public User(String name, int age, char gen, long phon, String bording, String dest, String email) {
		super();
		this.name = name;
		this.age = age;
		this.gen = gen;
		this.phon = phon;
		this.bording = bording;
		this.dest = dest;
		this.email = email;
	}

	// here displayUser not use , use toString
	public void displayUser() {
		System.out.println("Name:" + name);
		System.out.println("Age:" + age);
		System.out.println("Gender:" + gen);
		System.out.println("phon:" + phon);
		System.out.println("Bording:" + bording);
		System.out.println("Distination:" + dest);
		System.out.println("Email" + email);
	}

	@Override
	public String toString() {
		return name;
	}

}
