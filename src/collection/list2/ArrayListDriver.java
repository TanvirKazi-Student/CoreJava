package collection.list2;

//add same data (homogenius)
public class ArrayListDriver<E> {

	public static void main(String[] args) {

		ArrayList<Integer> a1 = new ArrayList<Integer>();
		
		a1.add(10);// add as object
		a1.add(20);
		a1.add(30);
		a1.add(40);
		a1.add(50);
		a1.add(60);
		a1.add(70);
//		a1.add(7,80);//add as object perticular index
		a1.add(90);
		
		System.out.println(a1);
		a1.remove(Integer.valueOf(10));// remove as object
		System.out.println(a1);
		a1.remove(0);// remove as index
		System.out.println(a1);
		System.out.println(a1.size());
		a1.clear();
		System.out.println(a1.isEmpty());
		System.out.println(a1);
		System.out.println(a1.contains(20));
		System.out.println("----------------");

		ArrayList<Integer> a2 = new ArrayList<Integer>();
		
		a2.add(10);// add as object
		a2.add(20);
		a2.add(30);
		a2.add(40);
		a2.add(50);
		a2.add(60);
		a2.add(70);
		System.out.println(a2);

		ArrayList<Integer> a3 = new ArrayList<Integer>();
		
		a3.add(100);// add as object
		a3.add(200);
		a3.add(300);
		a3.add(400);
		a3.add(500);
		a3.add(600);
		a3.add(700);
		System.out.println(a3);

		System.out.println("Add All of a3");
		a2.addAll(a3);
		a2.remove((Integer) 500);
		System.out.println(a2);
		System.out.println("Remove All of a3");
//		a2.removeAll(a3);
		System.out.println(a2);
		
		ArrayList<Integer> a4 = new ArrayList<Integer>();
		
		a3.add(1);// add as object
		a3.add(100);
		a3.add(2);
		a3.add(20);
		a3.add(200);
		a3.add(0);
		System.out.println("Add All of a4 at index 5 of a2");
		a2.addAll(5, a4);
		System.out.println(a2);
		
//		a2.retainAll(a3);
		a2.shiftFirstToLast(a2);
		System.out.println(a2);

	}
}
