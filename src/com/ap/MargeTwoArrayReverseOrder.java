package com.ap;

import java.util.Arrays;

public class MargeTwoArrayReverseOrder {

	public static void main(String[] args) {
		int[] a = { 10, 20, 30, 40, 50, 60 };
		int[] b = { 70, 80, 90 };
		System.out.println(Arrays.toString(mareArrayReverse(a, b)));
	}

	public static int[] mareArrayReverse(int[] a, int[] b) {
		int k = 0;
		int[] c = new int[a.length + b.length];
		//reverese array
		for (int i = 0, j = b.length - 1; i < j; i++, j--) {
			int temp = b[i];
			b[i] = b[j];
			b[j] = temp;
		}
		//reverese array
		for (int i = 0, j = a.length - 1; i < j; i++, j--) {
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
		}
		//copy reverese array
		for (int i = 0; i < b.length; i++) {
			c[k++]=b[i];
		}
		//copy reverese array
		for (int i = 0; i < a.length; i++) {
			c[k++]=a[i];
		}
		return c;

	}
}
