package com.mp;

public class power {
	public static void main(String[] args) {
	    System.out.println(power(2, 4));;
		}

	public static int power(int base ,int raise) {
		int pow = 1;
		for (int i = 0; i < raise; i++) {
			pow = pow * base;
		}
		return pow;
	}
}
