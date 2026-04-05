package com.ap;

import java.util.Arrays;

public class RemoveFirst {

	public static void main(String[] args) {

		int[] a = { 3, 4, 6, 3, 2, 56, 7 };
		System.out.println(Arrays.toString(removeFirst(a)));
		
	}
	
		public static int[] removeFirst(int[] ar) {
			
				int[] newArr = new int[ar.length - 1];

				for (int i = 1; i < ar.length; i++) {
					newArr[i-1] = ar[i];
				}

				return newArr;
	}
}
