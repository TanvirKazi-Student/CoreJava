package com.ap;

//Find Sum of Even Numbers in Array
public class SumOfEvenElementArray {
	public static void main(String[] args) {
		int[] a = { 2,4,5,3};
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0) {
				sum = sum + a[i];
			}
		}
		System.out.println(sum);
	}
}
