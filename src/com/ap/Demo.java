package com.ap;

import java.util.Arrays;

//Remove duplicate from sorted array
public class Demo {

	public static void main(String[] args) {

		int[] num = { 5, 5, 7, 8, 8, 9, 9, 10, 10 };
		System.out.println(Arrays.toString(removeduplicated(num)));
	}

	public static int[] removeduplicated(int[] num) {
		int[] ans = new int[num.length];
		ans[0]=num[0];
		int k = 1;
		for (int i = 1; i < num.length; i++) {
			if (num[i] != num[i - 1] ) {
				ans[k] = num[i];
				k++;
			}
		}
		return ans;

	}

}
