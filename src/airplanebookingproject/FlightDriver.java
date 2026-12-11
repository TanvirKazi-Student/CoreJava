package airplanebookingproject;

public class FlightDriver {

	public static void main(String[] args) {

//		Flight f1 = new Flight("Air India", "AI101", "Pune", "Mumbai", "Domestic", "Economy", "10:30 AM", " 12:45 PM",
//				100, "Chhatrapati Shivaji Airport", "Indira Gandhi Airport");
//
//		System.out.println(f1);

		FlightDB f2 = new FlightDB();

		f2.addFlight("Air India", "AI101", "Pune", "Mumbai", "Domestic", "Economy", "06:30 AM", "07:30 AM", 150,
				"Pune Airport", "Chhatrapati Shivaji Maharaj International Airport");

		f2.addFlight("Air India", "AI102", "Pune", "Mumbai", "Domestic", "Economy", "10:30 AM", "11:30 AM", 150,
				"Pune Airport", "Chhatrapati Shivaji Maharaj International Airport");

		f2.addFlight("IndiGo", "6E234", "Pune", "Mumbai", "Domestic", "Economy", "10:30 AM", "11:25 AM", 150,
				"Pune Airport", "Chhatrapati Shivaji Maharaj International Airport");

		f2.addFlight("SpiceJet", "SG501", "Pune", "Delhi", "Domestic", "Economy", "08:00 AM", "10:00 AM", 1180,
				"Pune Airport", "Indira Gandhi International Airport");

		f2.addFlight("Air India", "AI805", "Pune", "Delhi", "Domestic", "Business", "08:00 AM", "10:05 AM", 1180,
				"Pune Airport", "Indira Gandhi International Airport");

		f2.addFlight("Vistara", "UK971", "Mumbai", "Bangalore", "Domestic", "Economy", "02:00 PM", "03:45 PM", 840,
				"Chhatrapati Shivaji Maharaj International Airport", "Kempegowda International Airport");

		f2.addFlight("IndiGo", "6E412", "Mumbai", "Bangalore", "Domestic", "Economy", "02:00 PM", "03:40 PM", 840,
				"Chhatrapati Shivaji Maharaj International Airport", "Kempegowda International Airport");

		f2.addFlight("Akasa Air", "QP1712", "Nagpur", "Hyderabad", "Domestic", "Economy", "05:45 PM", "07:00 PM", 500,
				"Dr. Babasaheb Ambedkar International Airport", "Rajiv Gandhi International Airport");

		f2.addFlight("Air India", "AI657", "Delhi", "Chennai", "Domestic", "Business", "07:15 PM", "10:00 PM", 1760,
				"Indira Gandhi International Airport", "Chennai International Airport");

		f2.addFlight("IndiGo", "6E721", "Hyderabad", "Kolkata", "Domestic", "Economy", "09:00 PM", "11:15 PM", 1180,
				"Rajiv Gandhi International Airport", "Netaji Subhas Chandra Bose International Airport");

		f2.addFlight("Air India", "AI147", "Delhi", "Paris", "International", "Business", "01:30 AM", "08:30 AM", 6580,
				"Indira Gandhi International Airport", "Charles de Gaulle Airport");

		f2.addFlight("Emirates", "EK501", "Mumbai", "Dubai", "International", "First Class", "04:20 AM", "06:00 AM",
				1920, "Chhatrapati Shivaji Maharaj International Airport", "Dubai International Airport");

		f2.addFlight("Qatar Airways", "QR557", "Mumbai", "Doha", "International", "Business", "04:20 AM", "05:50 AM",
				2300, "Chhatrapati Shivaji Maharaj International Airport", "Hamad International Airport");
		
     	f2.showFlightDB();
		
		System.out.println("----------------------------------");
		
//		f2.searchFlightDB("Pune", "Mumbai", null, null);
//		f2.searchFlightDB("Pune", "Mumbai", "06", null);
		f2.searchFlightDB("Pune", "Mumbai", "06", "Economy");

	}
}
