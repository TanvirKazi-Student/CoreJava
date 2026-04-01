package com.rp;

public class RecursiveReverseNumber {

	public static void main(String[] args) {
		System.out.println(recurtionReverseNumber(641389247, 0));
	}

	private static int recurtionReverseNumber(int n, int rev) {
		if (n != 0) {
			rev = rev * 10 + (n % 10);
			return recurtionReverseNumber(n / 10, rev);
		}
		return rev;
	}
}
