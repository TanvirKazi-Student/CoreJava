package collection.set;

import java.util.ArrayList;
import java.util.HashSet;

public class Hs2 {

	public static void main(String[] args) {

		ArrayList<Employee> emp = new ArrayList<Employee>();

		emp.add(new Employee("Mahesh", 5444, 35099.0, 3, "Software Developer"));
		emp.add(new Employee("Mahesh", 5444, 35099.0, 3, "Software Developer"));
		emp.add(new Employee("Ramesh", 5443, 35088.0, 4, "Software Tester"));
		emp.add(new Employee("Ramesh", 5443, 35088.0, 4, "Software Tester"));
		emp.add(new Employee("Raju", 5434, 35087.0, 1, "Software Developer"));
		emp.add(new Employee("Rani", 5433, 35078.0, 5, "Data Scienticst"));
		emp.add(new Employee("Rashmi", 5432, 35090.0, 4, "HR"));
		emp.add(new Employee("Rashmi", 5432, 35090.0, 4, "HR"));

		System.out.println(emp);

		for (Employee i : emp) {
			System.out.println(i);
		}

		System.out.println("------------------------------");

//		HashSet duplicate check karne ke liye hashCode() aur equals() use karta hai jo employee class me he
		HashSet<Employee> db = new HashSet<Employee>();

		db.add(new Employee("Mahesh", 5444, 35099.0, 3, "Software Developer"));
		db.add(new Employee("Mahesh", 5444, 35099.0, 3, "Software Developer"));
		db.add(new Employee("Ramesh", 5443, 35088.0, 4, "Software Tester"));
		db.add(new Employee("Ramesh", 5443, 35088.0, 4, "Software Tester"));
		db.add(new Employee("Raju", 5434, 35087.0, 1, "Software Developer"));
		db.add(new Employee("Rani", 5433, 35078.0, 5, "Data Scienticst"));
		db.add(new Employee("Rashmi", 5432, 35090.0, 4, "HR"));
		db.add(new Employee("Rashmi", 5432, 35090.0, 4, "HR"));

		System.out.println(db);

		for (Employee i2 : db) {
			System.out.println(i2.name);
		}

		System.out.println("--------------");

		ArrayList<Employee> q1 = new ArrayList<Employee>(db);

		System.out.println(q1);

	}

}
