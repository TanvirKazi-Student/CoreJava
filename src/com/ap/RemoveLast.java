package com.ap;

import java.util.Arrays;

public class RemoveLast {

	public static void main(String[] args) {
		
		int[] a = { 3, 4, 6, 3, 2, 56, 7 };
		System.out.println(Arrays.toString(removeLast(a, 7)));
		
	}
	
		public static int[] removeLast(int[] ar, int ele) {
			
				int[] newArr = new int[ar.length - 1];

				for (int i = 0; i < newArr.length; i++) {
					newArr[i] = ar[i];
				}

				return newArr;
			
	}
}
