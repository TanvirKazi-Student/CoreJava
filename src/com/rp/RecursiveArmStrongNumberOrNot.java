package com.rp;

public class RecursiveArmStrongNumberOrNot {
//number count of power of sum of each digit is equal to the orignal number
	public static void main(String[] args) {
		int num = 153;
		int ct = count(num, 0);// when use inside methode then change number every time when called
		System.out.println(recurtionArmstrongNumber(num, 0, ct) == num);

	}

	private static int recurtionArmstrongNumber(int num, int sum, int ct) {
		if (num != 0) {
			int last = num % 10;
			sum = sum + power(last, ct);
			return recurtionArmstrongNumber(num / 10, sum, ct);
		}
		return sum;
	}

	public static int power(int base, int raise) {
		return raise == 0 ? 1 : base * power(base, raise - 1);
	}

	public static int count(int num, int count) {
		return num == 0 ? count : count(num / 10, count + 1);

	}

}
