package mergesort;

import java.util.Arrays;

//one half sorted one half unsorted
//use two pointer approch
// you tub
public class MergeSortRecursive {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 23, 13, 56, 9 };
		int[] sorted = mergeSortRecursive(arr, 0, arr.length - 1);
		System.out.println(Arrays.toString(sorted));
	}

	public static int[] mergeSortRecursive(int[] arr, int str, int end) {
		  if (str == end) {
	            return new int[] { arr[str] };
	        }

		int mid = (str + end) / 2;
		int[] left = mergeSortRecursive(arr, str, mid);
		int[] right = mergeSortRecursive(arr, mid + 1, end);
		return marge(left, right);

	}

	public static int[] marge(int[] left, int[] right) {
		int[] ans = new int[left.length + right.length];
		int i = 0, j = 0, k = 0;
		while (i < left.length && j < right.length) {// not go out of bound so use this condition
			if (left[i] < right[j]) {
				ans[k++] = left[i++];
			} else {
				ans[k++] = right[j++];
			}
		}
		while (i < left.length) {
			ans[k++] = left[i++];
		}
		while (j < right.length) {
			ans[k++] = right[j++];
		}
		return ans;
	}
}
