package com.ap;

import java.util.Arrays;

//Remove duplicate from sorted array
public class Demo {

	public static void main(String[] args) {
		int[] a = { 5, 5, 7, 8, 8, 9, 9, 10, 10 };
		System.out.println(Arrays.toString(removeDuplicate(a)));

	}

	public static int[] removeDuplicate(int[] a) {
		int[] ans = new int[a.length];
		int i = 0;
		for (int j = 1, k = 0; j < a.length; j++) {
			if (a[i] != a[j]) {
				i++;
				a[i] = a[j];
				ans[k] = a[i];
			}
			
		}
		return ans;
	}

}
