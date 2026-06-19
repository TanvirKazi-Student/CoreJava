package collection.linkedlist;

import java.util.Collection;
import java.util.Iterator;

public class LinkedList<E> {

	Node<E> head;

	Node<E> tail;

	int count = 0;

	public LinkedList() {

	}

	public LinkedList(Collection<E> c) {
		Iterators<E> ref = new Iterators<>();
		while (ref.hasNext()) {
			ref.next();
		}
	}

	public E getFirst(E e) {
		return e;
	}

	public E getLast(E e) {
		return e;
	}

	public void add(E e) {
		// same as the addlast
	}

	public boolean addAll(Collection<E> c) {
		if (c != null && c instanceof LinkedList) {
			LinkedList<E> ref = (LinkedList<E>) c;
			Iterators<E> head = ref.iterate();
			while (head.hasNext()) {
				add(head.next());
			}
			return true;
		}
		return false;
	}

	public Iterators<E> iterate() {
		Iterators<E> ref = new Iterators<>(head, this, 0);
		return ref;
	}

	public Iterators<E> reverseIterate() {
		Iterators<E> ref = new Iterators<>(tail, this, size() - 1);
		return ref;
	}

	public int size() {
		return count;
	}

	public boolean isEmpty() {
		return size() == 0;
	}

	public boolean addFirst(E val) {
		if (head != null) {
			head = head.next;
			head.prev = null;
			return true;
		} else {
			return false;
		}
	}

	public boolean addLast(E val) {
		Node<E> newNode = new Node<>();
		if (tail != null) {
			tail.next = newNode;
			newNode.prev = tail;
			tail = newNode;
			count++;
			return true;
		}
		return false;
	}

	public boolean removeFirst() {
		if (size() == 1) {
			clear();
		} else if (size() > 1 && head != null) {
			head = head.next;
			head.prev = null;
			count--;
			return true;
		}
		return false;
	}

	public boolean removeLast() {
		if (tail != null) {
			tail = tail.prev;
			tail.next = null;
			count--;
			return true;
		}
		return false;
	}

	public boolean removeAll(Collection<E> c) {
		if (c != null && c instanceof LinkedList) {
			LinkedList<E> list = (LinkedList<E>) c;
			Iterators<E> head = list.iterate();
			while (head.hasNext()) {
				remove(head.next());
			}
			return true;
		}
		return false;
	}

	public void clear() {
		head = null;
		tail = null;
		count = 0;
	}

	public boolean contains(E ele) {
		Iterators<E> ref = new Iterators<E>();
		while (ref.hasNext()) {
			E val = ref.next();
			if (val.equals(ele)) {
				return true;
			}
		}
		return false;
	}

	public boolean remove(E e) {
		Iterators<E> head = iterate();
		while (head.hasNext()) {
			E val = head.next();
			if (val.equals(e)) {
				if (head.ct == 1) {
					removeFirst();
				} else if (head.ct == size()) {
					removeLast();
				} else {
					head.preRef.prev.next = head.currRef;
					head.currRef.prev.prev = head.preRef.prev;
					count--;
				}
				return true;
			}
		}
		return false;
	}

	public E get(int index) {
		// return the element
		return null;
	}

	public boolean retainAll(Collection<E> c) {
		if (c != null && c instanceof LinkedList) {
			LinkedList<E> temp = new LinkedList<E>();
			LinkedList<E> list2 = (LinkedList<E>) c;
			Iterators<E> ref = list2.iterate();
			while (ref.hasNext()) {
				E ele = ref.next();
				if (list2.contains(ele)) {
					temp.add(ele);
				}
			}
			if (temp.size() != 0) {
				head = temp.head;
				tail = temp.tail;
				count = temp.count;
				return true;
			}
		}
		return false;
	}

	public boolean containsAll(Collection<E> c) {
		if (c != null && c instanceof LinkedList) {
			LinkedList<E> list2 = (LinkedList<E>) c;
			Iterators<E> ref = list2.iterate();
			while (ref.hasNext()) {
				if (!contains(ref.next())) {
					return false;
				}
				return true;
			}
		}
		return false;

	}

	public String toString() {
		String s = "[";
		Iterators<E> head = iterate();
		while (head.hasNext()) {
			s = s + head.next() + ",";
		}
		s = s + "]";
		return s;
	}

	public boolean equles(Object o) {
		LinkedList<E> l = (LinkedList<E>) o;
		if (l != null && this.size() == l.size()) {
			Iterators<E> ref = iterate();
			Iterators<E> ref2 = l.iterate();
			while (ref2.hasNext()) {
				if (!ref.next().equals(ref2.next())) {
					return false;
				}
			}
		}
		return true;
	}

	public Object[] toArray() {
		Object[] ar = new Object[size()];
		int i = 0;
		Iterators<E> itr = iterate();
		while (itr.hasNext()) {
			ar[i++] = itr.next();
		}
		return ar;
	}

}
