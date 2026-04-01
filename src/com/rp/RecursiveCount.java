package com.rp;

public class RecursiveCount {
	public static void main(String[] args) {
		System.out.println(count(12323,0));
	}
	public static int count(int num, int count) {
		return num == 0 ? count : count(num / 10, count + 1);

	}
	
}
