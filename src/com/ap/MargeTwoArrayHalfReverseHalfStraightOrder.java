package com.ap;

import java.util.Arrays;

public class MargeTwoArrayHalfReverseHalfStraightOrder {

	public static void main(String[] args) {
		int[] a = { 10, 20, 30, 40, 50, 60 };
		int[] b = { 70, 80, 90 };
		System.out.println(Arrays.toString(margeArrayHalfReverseHalfStright(a, b)));
	}

	private static int[] margeArrayHalfReverseHalfStright(int[] a, int[] b) {
		int k = 0;
		int[] c = new int[a.length + b.length];
		
		//reverse array and copy
		for (int i = 0; i < b.length; i++) {
			c[b.length - 1 - i] = b[i];
			k++;
		}
		
		for (int i = 0; i < a.length; i++) {
			 c[k++]=a[i];
		}
	
		return c;
	}
}
