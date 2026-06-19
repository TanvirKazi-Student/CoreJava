package com.nt.twodap;

import java.util.Arrays;

public class ReverseOfArray {

	public static void main(String[] args) {
		
		int [] [] ar = {
				{1,2,3,6},
				{1,6,3,6},
				{4,5,6,7},
				{6,7,3,5},
		};
		
		for (int i = 0; i < ar.length; i++) {
		reverse(ar[i]);
		}
		
		for (int i = 0; i < ar.length; i++) {
			System.out.println(Arrays.toString(ar[i]));
		}
	}
	
	private static void reverse(int[] ar) {
	     for (int i = 0,  j = ar.length- 1 ;i<j; i++ , j--) {
			ar[i]=ar[i]+ar[j];
			ar[j]=ar[i]-ar[j];
			ar[i]=ar[i]-ar[j];
		}
	}
}
