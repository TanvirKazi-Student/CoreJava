package busbookingproject;

public class BusDriver {

	public static void main(String[] args) {

//		Bus b1 = new Bus("VRL", "MH12CJ3454", "Pune", "Bangluru", "Ac", "Seater", "6:00PM", "9:00AM", 980,
//				new String[] { "Jalhalli Cross", "Silk Board" }, new String[] { "BTM Layout", "Majestic" });
//
//		Bus b2 = new Bus("VRL", "MH12CJ3454", "Pune", "Bangluru", "Ac", "Seater", "6:00PM", "9:00AM", 980,
//				new String[] { "Jalhalli Cross", "Silk Board" }, new String[] { "BTM Layout", "Majestic" });
//
//		b1.displayBus();
//		b2.displayBus();

		BusDB db = new BusDB();

		db.addBus("VRL", "MH12CJ3454", "Pune", "Bangluru", "Ac", "Seater", "06:00PM", "09:00AM", 980,
				new String[] { "Katraj", "Swarget", "Deccan", "Wakad" },
				new String[] { "Jalhalli Cross", "Silk Board", "BTM Layout", "Majestic" });

		db.addBus("VRL", "MH12CJ3455", "Pune", "Bangluru", "Ac", "Seater", "05:00PM", "08:00AM", 980,
				new String[] { "Katraj", "Swarget", "Deccan", "Wakad" },
				new String[] { "Jalhalli Cross", "Silk Board", "BTM Layout", "Majestic" });

		db.addBus("VRL", "MH12CJ3456", "Pune", "Bangluru", "Ac", "Seater", "04:00PM", "07:00AM", 980,
				new String[] { "Katraj", "Swarget", "Deccan", "Wakad" },
				new String[] { "Jalhalli Cross", "Silk Board", "BTM Layout", "Majestic" });

		db.addBus("VRL", "MH12CJ3457", "Pune", "Bangluru", "Ac", "Seater", "03:00PM", "06:00AM", 980,
				new String[] { "Katraj", "Swarget", "Deccan", "Wakad" },
				new String[] { "Jalhalli Cross", "Silk Board", "BTM Layout", "Majestic" });

		db.addBus("VRL", "MH12CJ3458", "Pune", "Bangluru", "Ac", "Seater", "02:00PM", "05:00AM", 980,
				new String[] { "Katraj", "Swarget", "Deccan", "Wakad" },
				new String[] { "Jalhalli Cross", "Silk Board", "BTM Layout", "Majestic" });

		db.addBus("VRL", "MH12CJ3459", "Pune", "Bangluru", "Ac", "Seater", "07:00PM", "10:00AM", 980,
				new String[] { "Katraj", "Swarget", "Deccan", "Wakad" },
				new String[] { "Jalhalli Cross", "Silk Board", "BTM Layout", "Majestic" });

		db.addBus("VRL", "MH12CJ3460", "Pune", "Bangluru", "Ac", "Seater", "08:00PM", "11:00AM", 980,
				new String[] { "Katraj", "Swarget", "Deccan", "Wakad" },
				new String[] { "Jalhalli Cross", "Silk Board", "BTM Layout", "Majestic" });

		db.addBus("VRL", "MH12CJ3461", "Pune", "Bangluru", "Ac", "Seater", "09:00PM", "12:00AM", 980,
				new String[] { "Katraj", "Swarget", "Deccan", "Wakad" },
				new String[] { "Jalhalli Cross", "Silk Board", "BTM Layout", "Majestic" });

		db.addBus("Orange", "MH12CJ1002", "Nagpur", "Pune", "Non-AC", "Seater", "09:00", "19:00", 750,
				new String[] { "Nagpur", "Amravati" }, new String[] { "Ahmednagar", "Pune" });

		db.addBus("SRS", "MH12CJ1003", "Mumbai", "Hyderabad", "AC", "Sleeper", "10:00", "22:00", 900,
				new String[] { "Mumbai", "Pune" }, new String[] { "Solapur", "Hyderabad" });

		db.addBus("Shivneri", "MH12CJ1004", "Pune", "Mumbai", "AC", "Seater", "06:00", "10:00", 180,
				new String[] { "Pune", "Lonavala" }, new String[] { "Panvel", "Mumbai" });

		db.addBus("RedBus", "MH12CJ1005", "Aurangabad", "Nagpur", "Non-AC", "Sleeper", "07:00", "16:00", 500,
				new String[] { "Aurangabad", "Jalna" }, new String[] { "Wardha", "Nagpur" });

		db.addBus("Mahendra", "MH12CJ1006", "Kolhapur", "Pune", "AC", "Seater", "05:00", "11:00", 300,
				new String[] { "Kolhapur", "Satara" }, new String[] { "Shirwal", "Pune" });

		db.addBus("Neeta", "MH12CJ1007", "Nashik", "Mumbai", "AC", "Sleeper", "10:00", "15:00", 200,
				new String[] { "Nashik", "Igatpuri" }, new String[] { "Thane", "Mumbai" });

		db.addBus("Shivneri", "MH12CJ1004", "Pune", "Mumbai", "AC", "Seater", "06:00", "10:00", 180,
				new String[] { "Pune", "Lonavala" }, new String[] { "Panvel", "Mumbai" });

		db.addBus("RedBus", "MH12CJ1005", "Aurangabad", "Nagpur", "Non-AC", "Sleeper", "07:00", "16:00", 500,
				new String[] { "Aurangabad", "Jalna" }, new String[] { "Wardha", "Nagpur" });

		db.addBus("Mahendra", "MH12CJ1006", "Kolhapur", "Pune", "AC", "Seater", "05:00", "11:00", 300,
				new String[] { "Kolhapur", "Satara" }, new String[] { "Shirwal", "Pune" });

		db.addBus("Neeta", "MH12CJ1008", "Nashik", "Mumbai", "AC", "Sleeper", "11:00", "16:00", 200,
				new String[] { "Nashik", "Igatpuri" }, new String[] { "Thane", "Mumbai" });

		System.out.println("----------------------------");

//		db.showBusDB();

//		System.out.println("----------------------------");

//		db.searchBus("Pune", "Bangluru", "-");
		db.searchBus("Nashik", "Mumbai", "10:00");

		System.out.println("----------------------------");

		Bus b1 = db.selectBus(1);

//		b1.showSets();

		System.out.println("------------------------");

		// Row A
//		Passenger 1
		b1.bookSeat("Raju", 25, 'M', 9876567687L, "Nashik", "Thane", "raju@gmail.com", 'A', 1, 1);

//		Passenger 2
		b1.bookSeat("Rani", 32, 'F', 8765457898L, "Nashik", "Thane", "rani@gmail.com", 'A', 3, 1);

//      Passenger 1
		b1.bookSeat("Raja", 25, 'M', 9876567687L, "Nashik", "Thane", "raja@gmail.com", 'A', 2, 1);

//      Passenger 2
		b1.bookSeat("Ranu", 30, 'F', 9876543211L, "Nashik", "Thane", "ranu@gmail.com", 'A', 4, 1);
//
//		// Row B
//		b1.bookSeat("Amit", 30, 'M', 9876543211L, "Nashik", "Thane", "amit@gmail.com", 'B', 2, 1);
//		b1.bookSeat("Priya", 24, 'F', 9988776655L, "Nashik", "Thane", "priya@gmail.com", 'B', 4, 1);
//
//		// Row C
//		b1.bookSeat("Rahul", 35, 'M', 9876541111L, "Nashik", "Thane", "rahul@gmail.com", 'C', 1, 1);
//		b1.bookSeat("Sneha", 26, 'F', 9876542222L, "Nashik", "Thane", "sneha@gmail.com", 'C', 4, 1);
//
//		// Row D
//		b1.bookSeat("Vikas", 29, 'M', 9876543333L, "Nashik", "Thane", "vikas@gmail.com", 'D', 2, 1);
//		b1.bookSeat("Pooja", 27, 'F', 9876544444L, "Nashik", "Thane", "pooja@gmail.com", 'D', 3, 1);
//
//		// Row E
//		b1.bookSeat("Ajay", 31, 'M', 9876545555L, "Nashik", "Thane", "ajay@gmail.com", 'E', 1, 1);
//		b1.bookSeat("Neha", 22, 'F', 9876546666L, "Nashik", "Thane", "neha@gmail.com", 'E', 3, 1);

		// Row F
//		Add two Passenger Adgsent
//		b1.bookSeat("Raja", 25, 'M', 9876567687L, "Nashik", "Thane", "raja@gmail.com", 'F', 1, 2);
//		Rani 23 F 9876543210 rani@gmail.com A 2

		// Row G
//		Add two Passenger window		
//		b1.bookSeat("Amit", 30, 'M', 9876543211L, "Nashik", "Thane", "amit@gmail.com", 'G', 1, 2);
//		Komal 24 F 9876500007 komal@gmail.com H 2

		// Row H
//      Same Gender Adjacent Seat
		b1.bookSeat("Kavya", 23, 'F', 9876500004L, "Nashik", "Thane", "kavya@gmail.com", 'H', 2, 1);
		
		b1.bookSeat("Rashid", 23, 'M', 9876500004L, "Nashik", "Thane", "rashid@gmail.com", 'H', 1, 2);
//		Komal 24 F 9876500007 komal@gmail.com H 3
		
//		b1.showSets();

	}
}
