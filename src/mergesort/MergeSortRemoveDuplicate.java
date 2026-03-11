package mergesort;

import java.util.Arrays;
//Merge two sorted arrays but remove duplicate elements.
//Find the union of two sorted arrays (remove duplicates).
//this not complite code 
public class MergeSortRemoveDuplicate {

	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 5 };
		int[] b = { 2, 3, 4, 6 };
//Output
//[1,2,3,4,5,6]
		System.out.println(Arrays.toString(merge(a, b)));
	}

	public static int[] merge(int[] a, int[] b) {
		int ans[] = new int[a.length + b.length];
		int i = 0, j = 0, k = 0;

		while (i < a.length && j < b.length) {
			if (a[i] <= b[j]) {
				ans[k++] = a[i++];
			} else {
				ans[k++] = b[j++];
			}
		}
		while (i < a.length) {
			ans[k++] = a[i++];
		}
		while (j < b.length) {
			ans[k++] = b[j++];
		}
		return ans;

	}

}
