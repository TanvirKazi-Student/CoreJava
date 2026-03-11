package patternprogram;

public class Pattern3 {
	public static void main(String[] args) {
		for (int i = 1; i <= 4; i++) {// 1234
			for (int j = 4; j >= i; j--) {// 4321/432/43/4
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
