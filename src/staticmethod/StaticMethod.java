package staticmethod;

public class StaticMethod {

	static double pi = 3.14;

	public static void main(String[] args) {
		System.out.println("Initial pi Values: " + pi);
		System.out.println(areaOfCircle(100));
		System.out.println(perimeterOfCircle(100));
	}

	public static double areaOfCircle(int radius) {
		double areaOfCircle = pi * radius * radius;
		return areaOfCircle;
	}

	public static double perimeterOfCircle(int radius) {
		double perimeterOfCircle = 2 * (pi * radius);
		return perimeterOfCircle;
	}

}
