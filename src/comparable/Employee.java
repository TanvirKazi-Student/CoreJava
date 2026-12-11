package comparable;

import java.util.Objects;

public class Employee<T> implements comparable<T> {

	String name;
	int id;
	double salary;
	int experience;
	String designation;

	public Employee() {

	}

	public Employee(String name, int id, double salary, int experience, String designation) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
		this.experience = experience;
		this.designation = designation;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", salary=" + salary + ", experience=" + experience
				+ ", designation=" + designation + "]";
	}

	@Override
	public int comparaTo(Employee<T> o) {
		if (this.salary > o.salary) {
			return 1;
		} else if (this.salary < o.salary) {
			return -1;
		} else {
			return 0;
		}
	}

	@Override
	public boolean equals(Object o) {
		if (o != null) {
			Employee e = (Employee) o;
			if (this.id == e.id && this.salary == e.salary && this.name == e.name && this.experience == e.experience
					&& this.designation == e.designation) {
				return true;
			}
		}
		return false;

	}
}
