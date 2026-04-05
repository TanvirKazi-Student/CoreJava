package com.ap;

import java.util.Arrays;

public class InsertOnArrayIntoAnotherArraySpecificIndex {

	public static void main(String[] args) {
		int[] a = { 10,20,30,40 };
		int[] b = {1 ,2 ,3};
		System.out.println(Arrays.toString(insertArray(a, 2, b)));
	}

	public static int[] insertArray(int[] ar, int index, int[] b) {
		if (index >= 0 && index < ar.length) {
			int[] ans = new int[ar.length + b.length];
			int k = 0; // pointer for original array a
			for (int i = 0; i < ans.length; i++) {
				if (i < index) {
					ans[i] = ar[k++];
				}	else if (i == index) {
					for (int j = 0; j < b.length; j++) {
						ans[i] = b[j];
						i++;
					}
					i--;
				}else {
					ans[i]=ar[k++];
				}
			}
			return ans;
		} else {
			return ar; // Return original array if index is invalid
		}
	}

}
