package com.ap;
//Find the Average of Array Elements
public class AvgOfArray {
public static void main(String[] args) {
	int [] a= {70, 80, 90, 60};
	int sum = 0;
	int ct = 0;
	for (int i = 0; i < a.length; i++) {
		sum = sum + a[i];
		ct++;
	}
	int avg=sum/ct;
	System.out.println(sum);
	System.out.println(avg);
}
}
