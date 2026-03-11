package patternprogram;

import java.util.Iterator;

public class Pattern4 {
	public static void main(String[] args) {
		for (int i = 1; i <= 4; i++) {// 1234
			for (int j = 1; j <= i; j++) {// 1/12/123/1234
				System.out.print("*");
			}
			System.out.println();
		}

		for (int i = 1; i <= 4; i++) {// 1234
			for (int j = 4; j >= i; j--) {// 4321//432//43//4
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
