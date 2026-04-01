package com.rp;

public class RecurtionNumberPrimeOrNot {
	public static void main(String[] arges) {
		if (chekPrime(7, 2)) {
			System.out.println("it's prime number");
		} else {
			System.out.println("it's not prime number");
		}
	}

	public static boolean chekPrime(int num, int den) {
		if (num <= 1) {
			return false;
		}
		if (den * den > num) {
			return true;
		}
		if (num % den == 0) {
			return false;
		}
		return chekPrime(num, den + 1);

	}
}