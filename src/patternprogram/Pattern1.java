package patternprogram;

public class Pattern1 {
	public static void main(String[] args) {
		for (int i = 1; i <= 4; i++) {// 1234
			for (int j = 1; j <= 4; j++) {// 1234/1234/1234/1234
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
