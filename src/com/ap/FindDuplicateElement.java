package com.ap;

import java.util.Arrays;
// based on frequncy
public class FindDuplicateElement {
	// hash set use this logic internally
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 5, 6, 6, 4, 3, 2, 6 };
		System.out.println(Arrays.toString(FindFrequncyOfEachElement(a)));
	}

	public static int[] FindFrequncyOfEachElement(int[] a) {
		int[] ct = new int[a.length];// use for store count

		for (int i = 0; i < a.length; i++) {

			if (ct[i] != -1) {
				int count = 1;

				for (int j = i + 1; j < a.length; j++) {
					if (a[i] == a[j]) {
						count++;
						ct[j] = -1;
					}
				}
				ct[i] = count;// ct[0] = 1;
				if (ct[i] > 1) {
					System.out.println(a[i]);
				}
			}
		}
		return ct;

	}
}
