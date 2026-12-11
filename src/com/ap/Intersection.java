package com.ap;

import java.util.Arrays;

// First undestand the union 
public class Intersection {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		int[] b = { 2, 3, 6 };
		System.out.println(Arrays.toString(union(a, b)));
	}

	private static int[] union(int[] a, int b[]) {

		boolean[] check = new boolean[b.length];

		int count = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < b.length; j++) {
				if (a[i] == b[j]) {
					check[j] = true;
					count++;
				}
			}
		}

		int[] ans = new int[count];
		int k = 0;
		for (int j = 0; j < b.length; j++) {
			if (check[j] == true) {
				ans[k] = b[j];
				k++;
			}
		}
		return ans;

	}
}
