package strack;

public interface LIFO<E> {

	boolean push(E ele);

	E pop();

	boolean isEmpty();

	int contains(E e);

	int size();

	String toSring();
}
