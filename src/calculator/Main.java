package calculator;

import java.util.Scanner;

public class Main {// sc not change then declear final.
	private static final Scanner sc = new Scanner(System.in);
	// ops not change then declear final.
	private static final Mathopration ops = new Mathopration();

	public static void showdata() {
		System.out.println("1.Enter one for Additon");
		System.out.println("2.Enter two for Sustraction");
		System.out.println("3.Enter three for Multipication");
		System.out.println("4.Enter four for Division");

	}

	public static int getdata() {
		Mathopration s = new Mathopration();
		System.out.println("Enter your choise hear");
		int choise = sc.nextInt();
		return choise;

	}

	public static void disidOpration(int choise) {
		if (choise == 1) {
			System.out.println("Enter the two number for addition");
			int a = sc.nextInt();
			int b = sc.nextInt();
			ops.add(a, b);

		} else if (choise == 2) {
			System.out.println("Enter the two number Sustraction");
			int a = sc.nextInt();
			int b = sc.nextInt();
			ops.sub(a, b);

		} else if (choise == 3) {
			System.out.println("Enter the two number for Multipication");
			int a = sc.nextInt();
			int b = sc.nextInt();
			ops.mul(a, b);
		} else if (choise == 4) {
			System.out.println("Enter the two number for Division");
			int a = sc.nextInt();
			int b = sc.nextInt();
			ops.div(a, b);

		} else {
			System.out.println("choise invalid number");
		}
	}

	public static void main(String[] args) {
		while (true) {
			Main.showdata();
			int choise = Main.getdata();
			Main.disidOpration(choise);
		}
	}

}
