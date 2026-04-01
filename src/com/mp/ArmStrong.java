package com.mp;

//An Armstrong number equals the sum of its own digits, each raised to the power of the total number of digits
import java.util.Scanner;

public class ArmStrong {

	public static boolean isArmStrong(int num) {
		int sum = 0;
		int temp = num;
		int count = count(num);

		for (int i = num; i != 0; i = i / 10) {
			int last = i % 10;// 5,4,1
			int power = power(last, count);
			sum = sum + power;
		}

		return temp == sum;
	}

	public static int count(int num) {
		int count = 0;
		for (int i = num; i != 0; i = i / 10) {
			count++;
		}
		return count;
	}

	public static int power(int last, int count) {
		int power = 1;
		for (int times = 0; times < count; times++) {
			power *= last;// 125,27,1
		}
		return power;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("Enter the number");
			int num = sc.nextInt();
			if (isArmStrong(num)) {
				System.out.println("Number is armstrong");
			} else {
				System.out.println("Number is not armstrong");
			}
		}

	}
}
