package com.rp;

public class RecursivePalindromOrNot {
	public static void main(String[] args) {
		int num = 131;
		System.out.println(recurtionReverseNumber(131, 0) == num);
	}

	private static int recurtionReverseNumber(int n, int rev) {
		if (n != 0) {
			rev = rev * 10 + (n % 10);
			return recurtionReverseNumber(n / 10, rev);

		}
		return rev;
	}
}
