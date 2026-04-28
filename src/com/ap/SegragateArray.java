package com.ap;

import java.util.Arrays;

//segragate positive and negative element in one side
public class SegragateArray {

	public static void main(String[] args) {
		int[] a = { 3, 5, -2, 0, 37, -3, 23, -4 };
		segragate(a);
		System.out.println(Arrays.toString(a));
	}

	public static void segragate(int[] a) {
		int i = 0, j = a.length - 1;
		while (i < j) {  //pointer not cross each othe
			while (i <= j && a[i] <= 0) {
				i++;
			}
			while (j >= i && a[j] >= 0) {
				j--;
			}
			if (i < j) {
				int temp = a[i];
				a[i] = a[j];
				a[j] = temp;
			}

		}
	}

}
