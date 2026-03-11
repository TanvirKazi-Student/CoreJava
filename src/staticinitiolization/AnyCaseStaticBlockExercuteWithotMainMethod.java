package staticinitiolization;

public class AnyCaseStaticBlockExercuteWithotMainMethod {

	static int x =10;
	static {
		System.out.println(x);
		System.exit(x);
	}
	
}
