package com.ap;

import java.util.Arrays;

public class MergeAtIndex {

	public static void main(String[] args) {
		System.out.println(Arrays.toString(mergeAtIndex(new int[] { 10, 20, 30, 40 }, new int[] { 1, 2, 3 }, 4)));
	}

	public static int[] mergeAtIndex(int[] a, int[] b, int index) {
		int[] ans = new int[a.length + b.length];
		int i = 0; // Pointer for array a
		int j = 0; // Pointer for array b
		if (index >= 0 && index <= a.length) {
			for (int k = 0; k < ans.length; k++) {
				if (k < index) {
					ans[k] = a[i++];
				} else if (j < b.length) {
					ans[k] = b[j++];
				}
			}
			return ans;
		}
		return a;
	}


}
