package busbookingproject;

import java.util.Arrays;
import java.util.Scanner;

public class Bus {

	String name;
	String no;
	String start;
	String end;
	String type;
	String setType;
	String startTime;
	String endTime;
	int dist;
	String[] bording;
	String[] drop;

	User[][] seats = new User[10][4];

	public Bus() {

	}

	public Bus(String name, String no, String start, String end, String type, String setType, String startTime,
			String endTime, int dist, String[] bording, String[] drop) {
		super();
		this.name = name;
		this.no = no;
		this.start = start;
		this.end = end;
		this.type = type;
		this.setType = setType;
		this.startTime = startTime;
		this.endTime = endTime;
		this.dist = dist;
		this.bording = bording;
		this.drop = drop;
		System.out.println("Bus Registered");
	}

	public void showSets() {
		System.out.println("-------------------------");
		for (int i = 0; i < seats.length; i++) {
			for (int j = 0; j < seats[i].length; j +=2) {
				System.out.print(seats[i][j] + " " + seats[i][j + 1] + " ");
			}
			System.out.println();
		}
		System.out.println("------------------");
	}

	public void displayBus() {
		System.out.println("------------------");
		System.out.println("Name: " + name);
		System.out.println("Route: " + start + " to " + end);
		System.out.println("Boarding Points: " + Arrays.toString(bording));
		System.out.println("Drop Off Points: " + Arrays.toString(drop));
		System.out.println("Bus no: " + no);
		System.out.println("------------");
	}

//	char row,         // seat row (A,B,C,D...)
//	int seatNo,       // seat number (1,2,3,4)
//	int noOfSeats     // total kitni seats book karni hain

	public void bookSeat(String name, int age, char gen, long phon, String bording, String dest, String email, char row,
			int seatNo, int noOfSeats) {
		showSets();
		int i = row - 65;
		int j = seatNo - 1;
		if (noOfSeats == 1) {
			if (row >= 'A' && row <= 'J' && seatNo > 0 && seatNo <= 4) {
				if (seats[i][j] == null) {
					if (j % 2 == 0 && seats[i][j + 1] == null || j % 2 != 0 && seats[i][j - 1] == null) {//book one seat said by side check gender
						if (checkStartPoints(bording) && checkDropPoints(dest)) {
							reserveSeats(i, j, name, age, gen, phon, bording, dest, email);
						} else {
							System.out.println("Invalid start and drop point");
						}
					} else if(j%2 == 0 && seats[i][j+1].gen==gen || j%2 != 0 && seats[i][j-1].gen==gen) {
						if (checkStartPoints(bording) && checkDropPoints(dest)) {
							reserveSeats(i, j, name, age, gen, phon, bording, dest, email);
						} else {
							System.out.println("Invalid start and drop point");
						}
					}
						else {
						if (gen == 'M') {
							System.out.println("This seat Reserve for female");
						} else {
							System.out.println("This seat Reserve for male");
						}
					}
				}
				else {
					System.out.println("seat allready booked");
				}
			} else {
				System.out.println("Invalid seat info");
			}
		}else if (noOfSeats > 1 && noOfSeats <= 2) {

			Scanner sc = new Scanner(System.in);

			System.out.println("Enter the second travellers details!");

			System.out.println("Enter the name : ");
			String name2 = sc.nextLine();

			System.out.println("Enter the age : ");
			int age2 = sc.nextInt();

			System.out.println("Enter the Gender :");
			char gen2 = sc.next().charAt(0);

			System.out.println("Enter the phon : ");
			Long phon2 = sc.nextLong();

			System.out.println("Enter the email ID : ");
			String email2 = sc.next();

			System.out.println("Enter the row : ");
			char row2 = sc.next().charAt(0);

			System.out.println("Enter the seatNo : ");
			int seatNo2 = sc.nextInt();

			if (row2 >= 'A' && row2 <= 'J' && seatNo2 > 0 && seatNo2 <= 4) {
				int i2 = row2 - 65;
				int j2 = seatNo2 - 1;
				if ((i == i2 && j % 2 == 0 && j2 == j + 1 && seats[i][j] == null && seats[i2][j2] == null) //book two site adjacent same row [gender not matter]
						|| (i == i2 && j % 2 != 0 && j2 == j - 1 && seats[i][j] == null && seats[i2][j2] == null)) {
					if (checkStartPoints(bording) && checkDropPoints(dest)) {
						reserveSeats(i, j, name, age, gen, phon, bording, dest, email);
						reserveSeats(i2, j2, name2, age2, gen2, phon2, bording, dest, email2);
					} else {
						System.out.println("Invalid start and end point");
					}

				}
				
				else if (j % 2 == 0 && seats[i][j + 1] == null || j % 2 != 0 && seats[i][j - 1] == null) {//book two seat long long [window site]
					if (checkStartPoints(bording) && checkDropPoints(dest)) {
						seats[i][j] = new User(name, age, gen, phon, bording, dest, email);
						System.out.println(name + " Seat Booked!");

						if (j2 % 2 == 0 && seats[i2][j2 + 1] == null || j2 % 2 != 0 && seats[i2][j2 - 1] == null) {
							reserveSeats(i2, j2, name2, age2, gen2, phon2, bording, dest, email2);
						}

					} else {
						System.out.println("Invalid start and end point");
					}
				}

				else if (j % 2 == 0 && seats[i][j + 1].gen == gen || j % 2 != 0 && seats[i][j - 1].gen == gen) { //Same gender adjacent seat
					if (checkStartPoints(bording) && checkDropPoints(dest)) {
						reserveSeats(i, j, name, age, gen, phon, bording, dest, email); 
						
						if (j2 % 2 == 0 && seats[i2][j2 + 1] == null 
								|| j2 % 2 != 0 && seats[i2][j2 - 1] == null) {
							reserveSeats(i2, j2, name2, age2, gen2, phon2, bording, dest, email2);
						}
						else if (j2 % 2 == 0 && seats[i2][j2+1]!=null && seats[i2][j2 + 1].gen == gen || 
								j2 % 2 != 0 && seats[i2][j2-1]!=null&& seats[i2][j2 - 1].gen==gen) {
							reserveSeats(i2, j2, name2, age2, gen2, phon2, bording, dest, email2);
						}
						else {
							if (gen == 'M') {
								System.out.println(name2 + " seat could not be booked");
								System.out.println("This seat is reserved for female");
							} else {
								System.out.println(name2 + " seat could not be booked");
								System.out.println("This seat is reserved for male");
							}
						}
					}
				 else {
					System.out.println("Invalid start and drop point");
				}
				}
				
				else {
					if (gen == 'M') {
						System.out.println(name + " seat could not be booked");
						System.out.println("This seat is reserved for female");
					} else {
						System.out.println(name + " seat could not be booked");
						System.out.println("This seat is reserved for male");
					}
				}
		}
			}		
	}

	private boolean checkStartPoints(String bording) {
		for (int i = 0; i < this.bording.length; i++) {
			if (this.bording[i].equals(bording)) {
				return true;
			}
		}
		return false;
	}

	private boolean checkDropPoints(String drop) {
		for (int i = 0; i < this.drop.length; i++) {
			if (this.drop[i].equals(drop)) {
				return true;
			}
		}
		return false;
	}

	private void reserveSeats(int row, int colum, String name, int age, char gen, long phon, String bording,
			String dest, String email) {
		seats[row][colum] = new User(name, age, gen, phon, bording, dest, email);
		System.out.println(name + " Seat Booked!");
	}

	public String toString() {
		return "Bus [name=" + name + ", no=" + no + ", start=" + start + ", end=" + end + ", type=" + type
				+ ", setType=" + setType + ", startTime=" + startTime + ", endTime=" + endTime + ", dist=" + dist
				+ ", boarding=" + Arrays.toString(bording) + ", drop=" + Arrays.toString(drop) + "]";
	}

	public boolean equals(Object o) {
		return this.no.equals(((Bus) o).no);
	}

	public int hashCode() {
		return no.hashCode();
	}
}
