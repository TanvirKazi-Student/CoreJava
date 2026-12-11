package collection.set;

import java.util.Objects;

public class Employee   {

	String name;
	int id;
	double sal;
	int yoe;
	String role;

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(String name, int id, double sal, int yoe, String role) {
		super();
		this.name = name;
		this.id = id;
		this.sal = sal;
		this.yoe = yoe;
		this.role = role;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + "," + " id=" + id + ", " + "sal=" + sal + ", " + "yoe=" + yoe + ", " + "role="
				+ role + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (obj != null) {
			Employee e = (Employee) obj;
			if (this.name == e.name && this.id == e.id && this.sal == e.sal && this.yoe == e.yoe
					&& this.role == e.role) {
				return true;
			}
		}
		return false;
	}

	@Override
	public int hashCode() {
		return name.hashCode()+id+yoe+role.hashCode()+Double.hashCode(sal);
	}

}
