package studentdatabaseproject;

public class StudentDriver {

	public static void main(String[] args) {

		StudentDB sdb1 = new StudentDB("Root", "Root");

		sdb1.login("Root", "Root");

		sdb1.addStudent("Ramu", 21, 4, "B.tech", "O+", 'M', 102, 90);
		sdb1.addStudent("Sita", 20, 4, "B.tech", "A+", 'F', 101, 85);
		sdb1.addStudent("Amit", 22, 3, "BCA", "B+", 'M', 104, 78);
		sdb1.addStudent("Priya", 19, 2, "BSc", "O+", 'F', 103, 92);
		sdb1.addStudent("Rahul", 21, 4, "B.tech", "AB+", 'M', 105, 88);
		sdb1.addStudent("Neha", 20, 3, "BCA", "A+", 'F', 107, 95);
		sdb1.addStudent("Arjun", 23, 4, "B.tech", "B+", 'M', 106, 81);
		sdb1.addStudent("Neha", 20, 3, "BCA", "A+", 'F', 107, 95);
		sdb1.addStudent("Arjun", 23, 4, "B.tech", "B+", 'M', 106, 81);

		System.out.println("----------------------------------------------------");

		sdb1.printDB();

		System.out.println("----------------------------------------------------");

		System.out.println(sdb1.searchBy("name", "Amit"));
		System.out.println(sdb1.searchBy("age", 20));

		System.out.println("--------------------------------------------------------");

		System.out.println(sdb1.highestMarksCandidate());
		System.out.println(sdb1.secondHigHestMarksCandidate());
		System.out.println(sdb1.lowestMarksCandidate());
		System.out.println(sdb1.secondlowestMarksCandidate());

		System.out.println("-----------------------------------------------------------");

		sdb1.sortBy("roll");
		sdb1.sortBy("name");
		sdb1.printDB();

		System.out.println("-----------------------------------------------------------");

		sdb1.removedByName("Sita");
		sdb1.printDB();

	}
}
