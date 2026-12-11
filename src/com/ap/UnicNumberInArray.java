package com.ap;

import java.util.Arrays;
//Find Unique / Non-Repeating Element(s) 
//using nested loops, a HashMap for frequency
public class UnicNumberInArray {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 5, 6, 6, 4, 3, 2, 6 ,10};
		System.out.println(Arrays.toString(unicNumber(a)));
	}

	private static int[] unicNumber(int[] a) {
		int ct[] = new int[a.length];

		for (int i = 0; i < a.length; i++) {

			if (ct[i] != -1) {
				int count = 1;

				for (int j = i + 1; j < a.length; j++) {
					if (a[i] == a[j]) {
						count++;
						ct[j] = -1;
					}
				}
				ct[i] = count;
			}
			if (ct[i] == 1) {
				System.out.println(a[i]);
			}
		}
		return ct;
	}

}
