package com.rp;

public class Demo {

	public static void main(String[] args) {
		System.out.println(recurtionFibonacci(713, 0));
	}

	private static int recurtionFibonacci(int n, int rev) {
		if (n != 0) {
			rev = rev * 10 + (n % 10);
			return recurtionFibonacci(n / 10, rev);
		}
		return rev;
	}
}
