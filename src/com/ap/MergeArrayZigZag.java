package com.ap;

import java.util.Arrays;

//usesing 3 for loop
public class MergeArrayZigZag {
	public static void main(String[] args) {
		int[] a = { 9, 8, 6, 5, 3 };
		int[] b = { 4, 3, 2, 5, 3, 2 };
		System.out.println(Arrays.toString(MergeArrayZigZag(a, b)));
	}

	private static int[] MergeArrayZigZag(int[] a, int[] b) {
		int i = 0;
		int j = 0;
		int k = 0;
		int[] ans = new int[a.length + b.length];

		while (i < a.length && j < b.length) {
			ans[k++] = a[i++];
			ans[k++] = b[j++];
		}

		while (i < a.length) {
			ans[k++] = a[i++];
		}
		while (j < b.length) {
			ans[k++] = b[j++];
		}
		return ans;
	}

}
