package patternprogram;

import java.util.Iterator;

public class Pattern5 {
public static void main(String[] args) {
	for(int i = 1; i <= 4; i++) {//1234
		for(int j = 1; j <= i;j++) {//1/12/123/1234
			System.out.print("*");
		}
		System.out.println();
	}
	for(int i = 1; i <= 4; i++) {//1234
		for(int j = 3; j >= i; j--) {//321//32//3/0
			System.out.print("*");
		}
		System.out.println();
	}
}
}
