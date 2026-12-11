package com.ap;

import java.util.Arrays;

public class RemoveElementAtIndex {
//not prefered
	// also one way write which is good

	public static void main(String[] args) {
		int[] a = { 3, 4, 6, 3, 2 };
		System.out.println(Arrays.toString(removeElement(a, 6, 2)));
	}

	public static int[] removeElement(int[] a, int ele, int index) {
		if (index >= 0 && index < a.length) {
			int ans[] = new int[a.length - 1];

			for (int i = 0; i < index; i++) {
				ans[i] = a[i];
			}

			for (int i = index + 1; i < a.length; i++) {
				ans[i - 1] = a[i];

			}

			return ans;
		} else {
			return a; // Return original array if index is invalid
		}
	}
}
