package airplanebookingproject;

public class FlightDB {

	int count;
	Flight[] flights = new Flight[10];
	int startEndCount;
	Flight[] startEnds = new Flight[10];

	public boolean addFlight(String name, String no, String start, String end, String type, String classType,
			String startTime, String endTime, int dist, String departurAirport, String arrivalAirport) {
		if (count <= flights.length * 0.7) {
			flights[count] = new Flight(name, no, start, end, type, classType, startTime, endTime, dist,
					departurAirport, arrivalAirport);
			System.out.println(name + "Flight added!");
			count++;
			return true;
		} else {
			Flight[] temp = new Flight[flights.length * 2];
			for (int i = 0; i < count; i++) {
				temp[i] = flights[i];
			}
			flights = temp;
			flights[count] = new Flight(name, no, start, end, type, classType, startTime, endTime, dist,
					departurAirport, arrivalAirport);
			System.out.println(name + "Flight added");
			count++;
			return true;
		}
	}

	public void searchFlightDB(String start, String end, String timing, String classType) {
		if (timing != null) {
			for (int i = 0, j = 0; i < count; i++) {
				if (flights[i].start == start && flights[i].end == end
						&& flights[i].startTime.substring(0, 2).equals(timing.substring(0, 2))) {
					if (startEndCount <= startEnds.length) {
						startEnds[j] = flights[i];
					} else {
						Flight[] temp = new Flight[startEnds.length * 2];
						for (int k = 0; k < startEndCount; k++) {
							temp[k] = startEnds[k];
						}
						startEnds = temp;
						startEnds[j] = flights[i];
					}
					j++;
					startEndCount++;
				}
			}
		} else if (classType != null) {
			for (int i = 0, j = 0; i < count; i++) {
				if (flights[i].start == start && flights[i].end == end && flights[i].classType == classType) {
					if (startEndCount <= startEnds.length) {
						startEnds[j] = flights[i];
					} else {
						Flight[] temp = new Flight[startEnds.length * 2];
						for (int k = 0; k < startEndCount; k++) {
							temp[k] = startEnds[k];
						}
						startEnds = temp;
						startEnds[j] = flights[i];
					}
					j++;
					startEndCount++;
				}
			}

		} else {
			for (int i = 0, j = 0; i < count; i++) {
				if (flights[i].start == start && flights[i].end == end) {
					if (startEndCount <= startEnds.length) {
						startEnds[j] = flights[i];
					} else {
						Flight[] temp = new Flight[startEnds.length * 2];
						for (int k = 0; k < startEndCount; k++) {
							temp[k] = startEnds[k];
						}
						startEnds = temp;
						startEnds[j] = flights[i];
					}
					j++;
					startEndCount++;
				}
			}
		}

		if (startEndCount > 0) {
			for (int i = 0; i < startEndCount; i++) {
				System.out.println(startEnds[i]);
			}
		} else {
			System.out.println("No Flight available!");
		}
	}

	public void showFlightDB() {
		if (count > 0) {
			for (int i = 0; i < count; i++) {
				System.out.println(flights[i]);
			}
		} else {
			System.out.println("No Flight available!");
		}
	}
}
