package studentdatabaseproject;

public class StudentDB {

	private String user;
	private String pass;

	private Student[] db = new Student[10];

	private boolean checkLogin;

	private int size;

	public StudentDB(String user, String pass) {
		this.user = user;
		this.pass = pass;

		System.out.println("DB Created");
	}

	public boolean login(String user, String pass) {
		if (user.equals(this.user) && pass.equals(this.pass)) {
			checkLogin = true;
			System.out.println("login success");
		} else {
			System.out.println("Invalid cradantioals");
		}
		return false;
	}

	public boolean addStudent(String name, int age, int year, String degree, String blood, char gender, int roll,
			int marks) {
		if (checkLogin) {
			if (size < db.length * 0.7) {
				db[size] = new Student(name, age, year, degree, blood, gender, roll, marks);
				size++;
			} else {
				Student[] temp = new Student[db.length * 2];
				for (int i = 0; i < size; i++) {
					temp[i] = db[i];
				}
				db = temp;
				db[size] = new Student(name, age, year, degree, blood, gender, roll, marks);
				size++;
			}
			System.out.println("Studentdata added");
		} else {
			System.out.println("Plese login");
		}
		return true;

	}

	public void printDB() {
		if (checkLogin) {
			for (int i = 0; i < size; i++) {
				System.out.println(db[i]);
			}
		} else {
			System.out.println("Plese login");
		}
	}

	public boolean searchBy(String attri, Object val) {
		if (checkLogin) {
			for (int i = 0; i < size; i++) {
				switch (attri) {
				case "name":
					if (db[i].name.equals(val)) {
						return true;
					}
					break;
				case "age":
					if (db[i].age == Integer.parseInt(val.toString())) {
						return true;
					}
					break;
				case "year":
					if (db[i].year == Integer.parseInt(val.toString())) {
						return true;
					}
					break;
				case "degree":
					if (db[i].degree.equals(val)) {
						return true;

					}
					break;

				case "blood":
					if (db[i].blood.equals(val)) {
						return true;

					}
					break;

				case "gender":
					if (db[i].gender == Integer.parseInt(val.toString())) {
						return true;

					}
					break;

				case "roll":
					if (db[i].roll == Integer.parseInt(val.toString())) {
						return true;

					}
					break;

				case "marks":
					if (db[i].marks == Integer.parseInt(val.toString())) {
						return true;

					}
					break;

				}
			}
		}
		return false;
	}

//	public boolean serchByname(String name) {
//		if (checkLogin) {
//			for (int i = 0; i < size; i++) {
//				if (db[i].name.equals(name)) {
//					return true;
//				}
//			}
//		}
//		System.out.println("Plese login");
//		return false;
//
//	}
//
//	public boolean serchByRoll(int roll) {
//		if (checkLogin) {
//			for (int i = 0; i < size; i++) {
//				if (db[i].roll == roll) {
//					return true;
//				}
//			}
//		}
//		System.out.println("Plese login");
//		return false;
//	}
//
//	public boolean serchByAge(int age) {
//		if (checkLogin) {
//			for (int i = 0; i < size; i++) {
//				if (db[i].age == age) {
//					return true;
//				}
//			}
//		}
//		System.out.println("Plese login");
//		return false;
//	}
//
//	public boolean searchByYear(int year) {
//		if (checkLogin) {
//			for (int i = 0; i < size; i++) {
//				if (db[i].year == year) {
//					return true;
//				}
//			}
//		}
//		System.out.println("Plese login");
//		return false;
//	}
//
//	public boolean searchByDegree(String degree) {
//		if (checkLogin) {
//			for (int i = 0; i < size; i++) {
//				if (db[i].degree.equals(degree)) {
//					return true;
//				}
//			}
//		}
//		System.out.println("plase login");
//		return false;
//	}
//
//	public boolean searchByBlood(String blood) {
//		if (checkLogin) {
//			for (int i = 0; i < size; i++) {
//				if (db[i].blood.equals(blood)) {
//					return true;
//				}
//			}
//		}
//		System.out.println("plase login");
//		return false;
//
//	}
//
//	public boolean searchByGender(char gender) {
//		if (checkLogin) {
//			for (int i = 0; i < size; i++) {
//				if (db[i].gender == gender) {
//					return true;
//				}
//			}
//		}
//		System.out.println("plase login");
//		return false;
//	}
//
//	public boolean searchByMarks(int marks) {
//
//		if (checkLogin) {
//			for (int i = 0; i < size; i++) {
//				if (db[i].marks == marks) {
//					return true;
//				}
//			}
//		}
//		System.out.println("plase login");
//		return false;
//	}

	public int highestMarksCandidate() {
		if (checkLogin) {
			int max = Integer.MIN_VALUE;
			for (int i = 0; i < size; i++) {
				if (db[i].marks > max) {
					max = db[i].marks;
				}
			}
			return max;
		}
		System.out.println("please login");
		return -1;
	}

	public int secondHigHestMarksCandidate() {
		int max = Integer.MIN_VALUE;
		int secondmax = Integer.MIN_VALUE;
		if (checkLogin) {
			for (int i = 0; i < size; i++) {
				if (db[i].marks > max) {
					secondmax = max;
					max = db[i].marks;
				} else if (db[i].marks > secondmax && db[i].marks != max) {
					secondmax = db[i].marks;
				}
			}
			return secondmax;
		}
		System.out.println("Plese login");
		return -1;
	}

	public int lowestMarksCandidate() {
		if (checkLogin) {
			int low = Integer.MAX_VALUE;// 50
			for (int i = 0; i < size; i++) {
				if (low > db[i].marks) {
					low = db[i].marks;
				}
			}
			return low;
		}
		System.out.println("Plase login");
		return -1;
	}

	public int secondlowestMarksCandidate() {
		if (checkLogin) {
			int low = Integer.MAX_VALUE;
			int secondLow = Integer.MAX_VALUE;
			for (int i = 0; i < size; i++) {
				if (db[i].marks < low) {
					secondLow = low;
					low = db[i].marks;
				} else if (db[i].marks < secondLow && db[i].marks != low) {
					secondLow = db[i].marks;
				}
			}
			return secondLow;
		}
		System.out.println("Please login");
		return -1;
	}

	public void sortBy(String attri) {
		if (checkLogin) {
			if (attri == "name" || attri == "age" || attri == "year" || attri == "degree" || attri == "blood"
					|| attri == "gender" || attri == "roll" || attri == "marks") {
				for (int i = 0; i < size - 1; i++) {
					for (int j = 0; j < size - 1; j++) {
						if (comparBy(db[j], db[j + 1], attri) > 0) {
							Student temp = db[j];
							db[j] = db[j + 1];
							db[j + 1] = temp;

						}
					}
				}
			}
		}
	}

	private int comparBy(Student s1, Student s2, String attri) {
		switch (attri) {
		case "age":
			return compare(s1.age, s2.age);

		case "year":
			return compare(s1.year, s2.year);

		case "roll":
			return compare(s1.roll, s2.roll);

		case "marks":
			return compare(s1.marks, s2.marks);

		case "name":
			return s1.name.compareTo(s2.name);

		case "blood":
			return s1.blood.compareTo(s2.blood);
		}
		return 0;
	}

	private int compare(int d1, int d2) {
		if (d1 > d2) {
			return +1;
		} else if (d1 < d2) {
			return -1;
		} else {
			return 0;
		}
	}

//	// bubble sort
//	public void sortByRoll() {
//		if (checkLogin) {
//			for (int i = 0; i < size - 1; i++) {
//				for (int j = 0; j < size - 1 - i; j++) {
//					if (db[j].roll > db[j + 1].roll) {
//						Student temp = db[j];
//						db[j] = db[j + 1];
//						db[j + 1] = temp;
//					}
//				}
//			}
//		} else {
//			System.out.println("Please login");
//		}
//	}
//
//	// bubble sort
//	public void sortByName() {
//		if (checkLogin) {
//			for (int i = 0; i < size - 1; i++) {
//				for (int j = 0; j < size - 1 - i; j++) {
//					if (db[j].name.compareTo(db[j + 1].name) > 0) {
//						Student temp = db[j];
//						db[j] = db[j + 1];
//						db[j + 1] = temp;
//					}
//				}
//			}
//		} else {
//			System.out.println("Please login");
//		}
//	}
//
//	//// bubble sort
//	public void sortByAge() {
//		if (checkLogin) {
//			for (int i = 0; i < size - 1; i++) {
//				for (int j = 0; j < size - i - 1; j++) {
//					if (db[j].age > db[j + 1].age) {
//						Student temp = db[j];
//						db[j] = db[j + 1];
//						db[j + 1] = temp;
//					}
//				}
//			}
//		} else {
//			System.out.println("Please login");
//		}
//	}
//
//	//// merge sort
//	public void sortByMark() {
//		dived(db, 0, size - 1);
//	}
//
//	public static void dived(Student[] db, int str, int end) {
//		if (str < end) {
//			int mid = str + (end - str) / 2;
//			dived(db, str, mid);
//			dived(db, mid + 1, end);
//			conqure(db, str, mid, end);
//		}
//
//	}
//
//	public static void conqure(Student[] db, int str, int mid, int end) {
//		Student[] temp = new Student[end - str + 1];
//		int idx1 = str, idx2 = mid + 1, k = 0;
//		while (idx1 <= mid && idx2 <= end) {
//			if (db[idx1] != null && db[idx2] != null) {
//				if (db[idx1].marks < db[idx2].marks) {
//					temp[k++] = db[idx1++];
//				} else {
//					temp[k++] = db[idx2++];
//				}
//			}
//		}
//		while (idx1 <= mid) {
//			temp[k++] = db[idx1++];
//		}
//		while (idx2 <= end) {
//			temp[k++] = db[idx2++];
//		}
//
//		for (int i = 0; i < temp.length; i++) {
//			db[str + i] = temp[i];
//		}
//	}
//
//	// quick sort
//	public void sortByYear() {
//		quickSort(db, 0, size - 1);
//	}
//
//	public static void quickSort(Student[] db, int str, int end) {
//		if (str < end) {
//			int partIdx = partition(db, str, end);
//			quickSort(db, str, partIdx - 1);
//			quickSort(db, partIdx + 1, end);
//		}
//	}
//
//	public static int partition(Student[] db, int str, int end) {
//		Student piote = db[end];
//		int idx = str - 1, j;
//		for (j = str; j < end; j++) {
//			if (db[j].year <= piote.year) {
//				idx++;
//				Student temp = db[idx];
//				db[idx] = db[j];
//				db[j] = temp;
//			}
//		}
//		// pivit stor into meddale
//		idx++;
//		Student temp = db[idx];
//		db[idx] = piote;
//		db[end] = temp;
//
//		return idx;
//
//	}

	public boolean removedByName(String name) {
		if (checkLogin) {
			int i;
			for (i = 0; i < size; i++) {
				if (db[i].name.equals(name)) {
					break;
				}
			}
			if (i < size) {
				Student temp[] = new Student[db.length - 1];
				for (int j = 0; j < size; j++) {
					if (j < i) {
						temp[j] = db[j];
					} else if (j > i) {
						temp[j - 1] = db[j];
					}
				}
				size--;
				db = temp;
				System.out.println(name + " removed from DB ");
				return true;
			} else {
				System.out.println("Student not found");
				return false;
			}
		}
		System.out.println("Plese login");
		return false;
	}

	public void updateStudent() {

	}

	public void deleteStudent() {

	}

	public void RemoveDuplicate() {

	}

	// find position of the index

}
