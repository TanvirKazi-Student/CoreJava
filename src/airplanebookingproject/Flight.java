package airplanebookingproject;

import java.util.Arrays;

public class Flight {

	String name;              // Airline Name
	String no;                // Flight Number
	String start;             // Source City
	String end;               // Destination City
	String type;              // Domestic/International
	String classType;         // Economy/Business/First
	String startTime;         // Departure Time
	String endTime;           // Arrival Time
	int dist;                 // Distance
	String departureAirport;  // Departure Airport
	String arrivalAirport;    // Arrival Airport
	double fare;              // Ticket Price
	
	
	public Flight() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Flight(String name, String no, String start, String end, String type, String classType, String startTime,
			String endTime, int dist, String departureAirport, String arrivalAirport) {
		super();
		this.name = name;
		this.no = no;
		this.start = start;
		this.end = end;
		this.type = type;
		this.classType = classType;
		this.startTime = startTime;
		this.endTime = endTime;
		this.dist = dist;
		this.departureAirport = departureAirport;
		this.arrivalAirport = arrivalAirport;

		System.out.println("Flight Registered");
	}

	//This is not use real time use toString method
	public void displayFlight() {
		System.out.println("------------------");
		System.out.println("Name : " + name);
		System.out.println("Route : " + start + " to " + end);
		System.out.println("Departure Airport : " + departureAirport);
		System.out.println("Arrival Airport : " + arrivalAirport);
		System.out.println("Flight no : " + no);
		System.out.println("------------");

	}
	
	@Override
	public String toString() {
		return "\nFlight [name=" + name 
				+ ", no=" + no 
				+ ", start=" + start 
				+ ", end=" + end 
				+ ", type=" + type
				+ ", classType=" + classType 
				+ ", startTime=" + startTime 
				+ ", endTime=" + endTime
				+ ", dist=" + dist + " KM"
				+ ", departureAirport=" + departureAirport
				+ ", arrivalAirport=" + arrivalAirport 
				+ "]";
	}
}
