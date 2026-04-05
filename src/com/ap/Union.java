package com.ap;

import java.util.Arrays;

public class Union {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		int[] b = { 2, 3, 6 };
		System.out.println(Arrays.toString(union(a, b)));
	}

	public static int[] union(int[] a, int[] b) {
//		[T,T,F]
		boolean[] check = new boolean[b.length];
		int count = 0;// 2
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < b.length; j++) {
				if (a[i] == b[j]) {
					check[j] = true;
					count++;
				}
			}
		}
		int[] ans = new int[a.length + b.length - count];
		int k = 0;
		for (int i = 0; i < a.length; i++) {
			if (i < a.length) {
				ans[k] = a[i];
				k++;
			}
		}

		for (int j = 0; j < b.length; j++) {
			if (check[j] == false) {
				ans[k] = b[j];
				k++;
			}
		}
		return ans;
	}
}
