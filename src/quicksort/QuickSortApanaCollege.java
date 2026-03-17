package quicksort;

import java.util.Arrays;

//quicksort follow pivot & partition Approch
//timecomplexity o(nlogn)
//timecomplexity wostcase O(n2)
public class QuickSortApanaCollege {

	public static void main(String[] args) {
		int[] a = { 6, 3, 9, 5, 2, 8 };
		quickSort(a, 0, a.length - 1);
		System.out.println(Arrays.toString(a));
	}

	public static void quickSort(int[] a, int low, int high) {
		if (low < high) {
			int pIdx = partition(a, low, high);
			quickSort(a, low, pIdx - 1);
			quickSort(a, pIdx + 1, high);
		}
	}

	public static int partition(int[] a, int low, int high) {
		int pivot = a[high], idx = low - 1;
		for (int j = low; j < high; j++) {
			if (a[j] <= pivot) {
				idx++;
				// swap
				int temp = a[idx];
				a[idx] = a[j];
				a[j] = temp;
			}
		}
		// pivit stor into meddale
		idx++;
		int temp = a[idx];
		a[idx] = pivot;
		a[high] = temp;

		return idx;// pivot idx
	}

}
