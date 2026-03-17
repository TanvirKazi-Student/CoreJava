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

//6️⃣ Real Life Example (Sales Data)
//
//Suppose a shop records daily sales in an array.
//
//sales = {1000, 2000, 1500, 3000}
//
//Find:
//
//Total sales
//
//Average sales

//
//7️⃣ Find Pair With Given Sum
//
//Common coding test question
//
//Input
//
//[2,7,11,15]
//Target = 9
//
//Output
//
//2 + 7 = 9