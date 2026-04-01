package com.rp;

public class RecurtionRangeOfPrime {
	public static void main(String[] args) {
		rangOfPrime(1, 100);
	}

	public static void rangOfPrime(int start, int end) {
		if (start <= end) {
			if (prime(start, 2)) {
				System.out.println(start);
			}
			rangOfPrime(start + 1, end);
		}
	}

	public static boolean prime(int start, int den) {
		if (start <= 1) {
			return false;
		}
		if (den * den > start) {// use this go root n (den*den) best compar to (n/2)
			return true;
		}
		if (start % den == 0) {
			return false;
		}
		return prime(start, den + 1);

	}
}
