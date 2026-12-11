package com.ap;

public class CheckArraySortedOrNot {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		boolean b = isSorted(a);
		if (b) {
			System.out.println("sorted array");
		} else {
			System.out.println("not sorted array");
		}
	}

	public static boolean isSorted(int[] arr) {
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < arr[i - 1]) { // not use a[i] < a[i+1] return true
				return false;
			}
		}
		return true;
	}
}
