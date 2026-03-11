package patternprogram;

import java.util.Iterator;

public class Pattern7 {
	public static void main(String[] args) {
		for(int i = 0 ; i <= 4 ; i++ ) {
			for(int j = 4; j >= i;j--) {
				System.out.print(" ");
			}
			for(int k = 1 ;k <= i;k++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
