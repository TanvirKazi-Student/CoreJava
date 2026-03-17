package com.ap;

// Find Missing Number Using Sum Formula
public class FindMissingElementArray {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 5 };
		int sum = 0;
		int n = a.length + 1;
		for (int i = 0; i < a.length; i++) {
			sum=sum+a[i];
		}
		int expectedSum = n*(n+1)/2;
		int missing = expectedSum - sum;
		System.out.println(missing);
	}
}
