package collection.list;
//not add same data (hectroogenius)
public class ArrayListDriver {

	public static void main(String[] args) {
		
		ArrayList a1 = new ArrayList();

		a1.add(10);//add as object
		a1.add("Hello");
		a1.add(67.456);
		a1.add(true);
		a1.add('a');
		a1.add('a');
		a1.add(6, "Raju");//add as object perticular index
		a1.add(1000);
		
		System.out.println(a1);
//		a1.remove(Integer.valueOf(10));//remove as object
//		System.out.println(a1);
//		a1.remove(0);//remove as index
//		System.out.println(a1);
//		System.out.println(a1.size());
//		a1.clear();
//		System.out.println(a1.isEmpty());
//		System.out.println(a1);
//		System.out.println(a1.contains(20));
//		
//		
//		ArrayList a2 = new ArrayList();
//		
//		a2.add(30);
//		a2.add("Hello");
//		ArrayList a3 = new ArrayList();
//		a3.add(30);
//		a3.add("Hii");
//		System.out.println(a2.equals(a3));
	}
}
