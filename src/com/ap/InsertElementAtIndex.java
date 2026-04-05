package com.ap;

import java.util.Arrays;
// also one me way write which is good
public class InsertElementAtIndex {

	public static void main(String[] args) {
		int[] a = { 3, 4, 6, 3, 2 };
		System.out.println(Arrays.toString(insertElement(a, 23, 2)));
	}

	public static int[] insertElement(int[] a, int ele, int index) {
		if (index >= 0 && index < a.length) {
			int ans[] = new int[a.length + 1];

			for (int i = ans.length - 1; i >= index; i--) {
				ans[i] = a[i - 1];

			}
			ans[index] = ele;

			for (int i = 0; i < index; i++) {
				ans[i] = a[i];
			}
			return ans;
		} else {
			return a; // Return original array if index is invalid
		}
	}
}
