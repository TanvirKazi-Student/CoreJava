package com.nt.twodap;

import java.util.Arrays;

public class TransposeOfArray {

	public static void main(String[] args) {
		
		int [] [] ar = {
				{1,2,3,6},
				{1,6,3,6},
				{4,5,6,7},
				{6,7,3,5},
		};
		
		for (int i = 0; i < ar.length; i++) {
			for (int j = 0; j < ar[i].length; j++) {
				if (j>i) {
				int	temp=ar[i][j];
				ar[i][j]=ar[j][i];
				ar[j][i]=temp;
				}
			}
		}
		
		for (int i = 0; i < ar.length; i++) {
			System.out.println(Arrays.toString(ar[i]));
		}
	}
}
