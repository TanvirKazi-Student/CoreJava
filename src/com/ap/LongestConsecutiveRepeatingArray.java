package com.ap;

public class LongestConsecutiveRepeatingArray {
//Array
	public static void main(String[] args) {
		int[] a = { 1, 1, 2, 2, 2, 3, 4, 4, 4, 4, 4 };

		longesteRepatingSubSqunce(a);
	}

	public static void longesteRepatingSubSqunce(int[] a) {
		int count = 0, max = 0, index = 0;

		for (int i = 0; i < a.length - 1; i++) {
			if (a[i] == a[i + 1]) {
				count++;
				if (count > max) {
					max = count;
					index = i;
				}
			} else {
				count = 0;
			}
		}
		System.out.println("Element: " + a[index] + ", Length: " + (max + 1));
	}
}
