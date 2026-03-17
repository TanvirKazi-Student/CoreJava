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

		sdb1.printDB();

//		System.out.println(sdb1.serchByname("Amit"));
//		System.out.println(sdb1.serchByRoll(102));
//		System.out.println(sdb1.serchByAge(21));
//		System.out.println(sdb1.searchByYear(3));
//		System.out.println(sdb1.searchByBlood("O+"));
//		System.out.println(sdb1.searchByGender('M'));
//		System.out.println(sdb1.searchByMarks(85));

//	    System.out.println(sdb1.highestMarksCandidate());
//		System.out.println(sdb1.secondHigHestMarksCandidate());
//	    System.out.println(sdb1.lowestMarksCandidate());
//		System.out.println(sdb1.secondlowestMarksCandidate());

//		sdb1.sortByRoll();
//		sdb1.printDB();
//		sdb1.sortByName();
//		sdb1.printDB();
//		sdb1.sortByAge();
//		sdb1.printDB();
//		sdb1.sortByMark();
//		sdb1.printDB();
//		sdb1.sortByYear();
//		sdb1.printDB();

		sdb1.removedByName("Sita");
		sdb1.printDB();
//		sdb1.updateStudent("");

	}
}
