package com.ap;

import java.util.Arrays;

//use two pointer Approach (Unsorted Array)
public class RemoveDuplicates {

	public static void main(String[] args) {
		int[] ar = { 2, 4, 2, 3, 2, 1, 3, 6 };
		System.out.println(Arrays.toString(removeDuplicates(ar)));
//		System.out.println(Arrays.toString(frequncy(ar)));
	}

	// out put of frequncy method [3, 1, -1, 2, -1, 1, -1, 1]
	public static int[] removeDuplicates(int[] ar) {
		int[] ct = frequncy(ar);
		int count = 0;// 3
		for (int i = 0; i < ar.length; i++) {
			if (ct[i] == -1) {
				count++;
			}
		}
		// final out put[2,4,3,1,6]
		int[] ans = new int[ar.length - count];// 5=8-3
		for (int i = 0, j = 0; i < ar.length; i++) {
			if (ct[i] != -1) {
				ans[j] = ar[i];
				j++;
			}
		}
		return ans;
	}

	public static int[] frequncy(int[] ar) {
		int[] ct = new int[ar.length];

		for (int i = 0; i < ar.length; i++) {
			if (ct[i] != -1) {
				int count = 1;
				for (int j = i + 1; j < ar.length; j++) {
					if (ar[i] == ar[j]) {
						count++;
						ct[j] = -1;
					}
				}
				ct[i] = count;
			}
		}
		return ct;
	}
}
