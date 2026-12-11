package com.ap;

import java.util.Arrays;

public class FindFrequncyOfEachElement {
//hash set use this logic internally
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 5, 6, 6, 4, 3, 2, 6 };
		System.out.println(Arrays.toString(FindFrequncyOfEachElement(a)));
	}

	public static int[] FindFrequncyOfEachElement(int[] a) {
		int[] ct = new int[a.length];// use for store count

		for (int i = 0; i < a.length; i++) {

			if (ct[i] != -1) {
				int count = 1;

				for (int j = i + 1; j < a.length; j++) {
					if (a[i] == a[j]) {
						count++;
						ct[j] = -1;
					}
				}
				ct[i] = count;// ct[0] = 1;
				//"Frequency/occurance Print Karne Mein
				System.out.println(a[i] + " " + ct[i]);
			}

		}

		return ct;

	}
}

//1. Direct Coding Questions Based on This Exact Code
//An interviewer will ask: "Write a Java program without using Collections to..."
//

//if (ct[i] != -1) {
//System.out.println(a[i] + " -> " + ct[i] + " times");
//}
//How your code answers it: Print a[i] + " -> " + ct[i] wherever ct[i] != -1.
//
//"Remove duplicate elements from an unsorted array."
// 
//How your code answers it: Every index where ct[i] != -1 represents one unique occurrence. Copy a[i] (where ct[i] != -1) into a new result array.
//
//Unique Numbers Nikalne Mein
//if(ct[i]==1) {
//System.out.println(a[i]);
//}
//How your code answers it: Print a[i] wherever ct[i] == 1.
//
//"Print only the duplicate elements in an array."
//
//How your code answers it: Print a[i] wherever ct[i] > 1.
//
//"Find the first non-repeating element in an array."
//
//How your code answers it: Loop from i = 0 to a.length - 1 and return the first a[i] where ct[i] == 1.
//Find the most frequent (maximum occurring) element in an array."

//"//
//How your code answers it: Find the index i with the largest value in ct[i], then return a[i].
