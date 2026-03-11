package mergesort;

import java.util.Arrays;
//merge the sort by recursive (divide and conquer)
//timecomplexity is O(nlogn)
public class MergeSorteByApnaCollege {

	public static void main(String[] args) {
		int arr[] = { 6, 3, 9, 5, 2, 8 };
		divide(arr, 0, arr.length - 1);
		System.out.println(Arrays.toString(arr));
	}

	public static void divide(int arr[], int str, int end) {
		if (str < end) {
			int mid = str + (end - str) / 2;
			divide(arr, str, mid);
			divide(arr, mid + 1, end);
			conqure(arr, mid, str, end);
		}
	}

	public static void conqure(int arr[], int mid, int str, int end) {
		//create new empty arry for merge element
		int newMargeArray[] = new int[end - str + 1];
		
		int idx1 = str, idx2 = mid + 1, x = 0;
		while (idx1 <= mid && idx2 <= end) {
			if (arr[idx1] <= arr[idx2]) {
				newMargeArray[x++] = arr[idx1++];
			} else {
				newMargeArray[x++] = arr[idx2++];
			}
		}
		// Copy remaining elements from left
		while (idx1 <= mid) {
			newMargeArray[x++] = arr[idx1++];
		}
		// Copy remaining elements from right
		while (idx2 <= end) {
			newMargeArray[x++] = arr[idx2++];
		}
		// Copy back into original array
		for (int i = 0, j = str; i < newMargeArray.length; i++, j++) {
			arr[j] = newMargeArray[i];
		}
	}
}
