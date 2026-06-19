package strack;

import java.util.ArrayList;

public class Strack<E> implements LIFO<E> {

	ArrayList<E> list = new ArrayList<E>();

	public Strack() {

	}

	@Override
	public boolean push(E ele) {
		return list.add(ele);
	}

	@Override
	public E pop() {
		E ele = list.get(list.size() - 1);
		list.remove(ele);// list.size() - 1
		return null;
	}

	@Override
	public boolean isEmpty() {
		return list.isEmpty();
	}

	@Override
	public int contains(E e) {
		int index = list.indexOf(e);
		if (index != -1) {
			return index;
		}
		return list.size() - index;
	}

	@Override
	public int size() {
		return list.size();
	}

	@Override
	public String toSring() {
		return list.toString();
	}

}
