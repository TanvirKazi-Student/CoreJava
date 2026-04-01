package com.rp;

public class RecurtionFibonacciNumberOrNot {
	public static void main(String[] args) {
		System.out.println(checkFibo(20, 0, 1));

	}

	public static boolean checkFibo(int n, int n1, int n2) {
		if (n < n1) {
			return false;
		}
		if (n == n1) {
			return true;
		}
		return checkFibo(n - 1, n2, n1 + n2);
	}
}
