package strack;

import java.util.Arrays;

public class StrackDriver {

	public static void main(String[] args) {

		Strack<Integer> ar = new Strack<>();

		ar.push(10);
		ar.push(20);
		ar.push(30);
		ar.push(40);
		ar.push(50);
		ar.push(60);
		ar.push(70);
		ar.push(80);
		ar.push(90);
		ar.push(100);

		System.out.println(ar);

	}
}
