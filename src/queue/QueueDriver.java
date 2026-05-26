package queue;

import java.util.Arrays;

public class QueueDriver {

	public static void main(String[] args) {

		ArrayQueue<Integer> aq = new ArrayQueue<>();

		aq.add(10);// add as element(Object)
		aq.add(20);
		aq.add(30);
		System.out.println("After add");
		System.out.println(aq);

		aq.remove();// remove as element(Object)
		System.out.println("After remove");
		System.out.println(aq);

		aq.offer(40);// use for insert
		System.out.println("After offer");
		System.out.println(aq);

		System.out.println("After peek");
		System.out.println(aq.peek());// use for return first
		System.out.println(aq);

		System.out.println("After poll");
		System.out.println(aq.poll());// use for remove first
		System.out.println(aq);

		System.out.println("size");
		System.out.println(aq.size());
		System.out.println("is empty");
		System.out.println(aq.isEmpty());
		System.out.println("contains 30");
		System.out.println(aq.contains(30));

		System.out.println("----------------");

		ArrayQueue<Integer> aq2 = new ArrayQueue<Integer>();
		aq2.add(10);
		aq2.add(20);
		aq2.add(30);

		System.out.println(aq);
		System.out.println(aq2);
		System.out.println(aq.equals(aq2));

//		System.out.println("before shuffle "+aq);
//		aq.shuffle();
//		System.out.println("after shuffle "+aq);
	}
}
