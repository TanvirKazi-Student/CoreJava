package busbookingproject;

//Opration perform on bus so write seprate class (BusDB)
public class BusDB {

	int count;
	Bus[] buses = new Bus[10];

	int startEndCount;
	Bus[] startEnd = new Bus[10];

	public BusDB() {
		// TODO Auto-generated constructor stub
	}

	public boolean addBus(String name, String no, String start, String end, String type, String setType,
			String startTime, String endTime, int dist, String[] bording, String[] drop) {
		if (count <= buses.length * 0.7) {// 10 *0.7 = 7 menss count <= 7
			buses[count] = new Bus(name, no, start, end, type, setType, startTime, endTime, dist, bording, drop);
			System.out.println(name + "bus added!");
			count++;
			return true;
		} else {
			Bus[] temp = new Bus[buses.length * 2];
			for (int i = 0; i < count; i++) {
				temp[i] = buses[i];
			}
			buses = temp;
			buses[count] = new Bus(name, no, start, end, type, setType, startTime, endTime, dist, bording, drop);
			System.out.println(name + "bus added");
			count++;
			return true;
		}

	}

	public void searchBus(String start, String end, String timing) {
		if (timing != "-") {
			for (int i = 0, j = 0; i < count; i++) {
				if (buses[i].start == start && buses[i].end == end
						&& buses[i].startTime.substring(0, 2).equals(timing.substring(0, 2))) {
					if (startEndCount <= startEnd.length) {
						startEnd[j] = buses[i];
					} else {
						Bus[] temp = new Bus[startEnd.length * 2];
						for (int k = 0; k < startEndCount; k++) {
							temp[k] = startEnd[k];
						}
						startEnd = temp;
						startEnd[j] = buses[i];
					}
					j++;
					startEndCount++;
				}
			}
		} else {
			for (int i = 0, j = 0; i < count; i++) {
				if (buses[i].start == start && buses[i].end == end) {
					if (startEndCount <= startEnd.length) {
						startEnd[j] = buses[i];
					} else {
						Bus[] temp = new Bus[startEnd.length * 2];
						for (int k = 0; k < startEndCount; k++) {
							temp[k] = startEnd[k];
						}
						startEnd = temp;
						startEnd[j] = buses[i];
					}
					j++;
					startEndCount++;
				}
			}
		}
		if (startEndCount > 0) {
			for (int i = 0; i < startEndCount; i++) {
				System.out.println(startEnd[i]);
			}
		} else {
			System.out.println("No buses found");
		}
	}

	public void showBusDB() {
		if (count > 0) {
			for (int i = 0; i < count; i++) {
				System.out.println(buses[i]);
			}
		} else {
			System.out.println("No buses available!");
		}
	}

	public Bus selectBus(int choise) {
		if (choise > 0 && choise <= startEndCount) {
			System.out.println(startEnd[choise - 1]);
			return startEnd[choise - 1];

		} else {
			System.out.println("Invalid choose Bus!");
		}
		return null;

	}
}
