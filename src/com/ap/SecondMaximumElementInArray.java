package com.ap;

import java.util.Arrays;

public class SecondMaximumElementInArray {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 6, 5 };
		System.out.println(secondMaximumElementInArray(a));
	}

	public static int secondMaximumElementInArray(int[] a) {
		int max = Integer.MIN_VALUE;
		int secdMax = Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++) {
			// Firset execute if loop for //1,2,3,4,6
			if (a[i] > max) {
				secdMax = max;//0,1,2,3,4
				max = a[i];//1,2,3,4,6
			} 
			// then last excecute else if  for // 5
			else if (a[i] > secdMax && a[i] != max) {//5>4 && 5!=6
				secdMax = a[i];
			}
		}
		return secdMax;

	}
}
