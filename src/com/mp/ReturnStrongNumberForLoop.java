package com.mp;

import java.util.Scanner;
//A strong number sum of the factorials of its individual digits is equal to the original number. 
public class ReturnStrongNumberForLoop {

	private static boolean isStrong(int num) {
		int sum = 0;
		for (int i = num; i != 0; i = i / 10) {
			int last = i % 10;
			sum = sum + factorial(last);
		}
		return sum == num;
	}

	private static int factorial(int last) {
		int fact = 1;
		for (int i = last; i > 0; i--) {
			fact = fact * i;
		}
		return fact;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = sc.nextInt();
		if (isStrong(num)) {
			System.out.println("Strong Number");
		} else {
			System.out.println("Not Strong Number");
		}
	}
}
