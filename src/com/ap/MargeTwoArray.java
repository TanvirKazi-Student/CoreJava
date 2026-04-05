package com.ap;

import java.util.Arrays;

public class MargeTwoArray {

	public static void main(String[] args) {
		int[] a = { 9, 8, 6, 5, 3 };
		int[] b = { 4, 3, 2, 5, 3, 2 };
		System.out.println(Arrays.toString(margeArray(a, b)));
	}

	public static int[] margeArray(int[] a, int b[]) {
		int j = 0;
		int[] c = new int[a.length + b.length];
		for (int i = 0; i < a.length; i++) {
			c[j] = a[i];
			j++;
		}
		for (int i = 0; i < b.length; i++) {
			c[j] = b[i];
			j++;
		}
		return c;// returning reference
	}
}
