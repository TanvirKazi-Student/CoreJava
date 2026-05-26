package queue;

import java.util.Iterator;

public class ArrayQueue<E> implements Queue<E> {

	Object[] ar;
	int cap = Queue.initialcap;

	int ct = 0;

	public ArrayQueue() {
		ar = new Object[Queue.initialcap];
	}

	public ArrayQueue(int cap) throws Exception {
		if (cap >= 0) {
			this.cap = cap;

			ar = new Object[cap];
		} else {
			throw new Exception("A Queue Can not be the negative size");
		}
	}

	ArrayQueue(Queue<E> ref) {

	}

	public boolean add(E ele) {
		if (ele != null) {
			if (ct < ar.length * 0.75) {
				ar[ct] = ele;
				ct++;
				return true;
			} else {
				Object[] temp = new Object[ar.length * 2];
				for (int i = 0; i < ct; i++) {
					temp[i] = ar[i];
				}
				ar = temp;
				ar[ct] = ele;
				ct++;
				return true;
			}
		}
		return false;
	}

	public E element() {
		if (ar[0] != null) {
			return (E) ar[0];
		}
		return null;
	}

	public boolean offer(E ele) {
		return add(ele);
	}

	public E peek() {
		return element();
	}

	public E remove() {
		E val = (E) ar[0];

		for (int i = 1; i < ct; i++) {
			ar[i - 1] = ar[i];
		}
		ar[ct - 1] = null;
		ct--;

		return val;
	}

	public E poll() {
		if (ct == 0) {
			return null;
		}
		return remove();
	}

	public String toString() {
		String op = "[";
		for (int i = 0; i < ct; i++) {
			op = op + ar[i] + ",";
		}
		op = op + "]";
		return op;
	}

	
	public boolean isEmpty() {
		return ct == 0;
	}

	public int size() {
		return ct;
	}

	public boolean contains(E ele) {
		for (int i = 0; i < ct; i++) {
			if (ar[i].equals(ele)) {
				return true;
			}
		}
		return false;
	}

	public boolean equals(Object o) {
		ArrayQueue<E> ref = (ArrayQueue) o;
		for (int i = 0; i < ct; i++) {
			if (this.ar[i] != ref.ar[i]) {
				return false;
			}
			return true;
		}
		return false;
	}

	@Override
	public void shuffle() {
		for (int i = ct - 1; i > 0;) {
			int j = (int) (Math.random() * (i + 1));
			if (j != 0) {
				Object temp = ar[i];
				ar[i] = ar[j];
				ar[j] = temp;
				i--;
			}
		}
	}

	@Override
	public boolean makenextHead(E ele) {
		if (ele != null) {
			int index = indexOf(ele);
			if (index == 1) {
				return true;
			} else {
				int i = index == -1 ? ct : index;
				for (; i > 1; i--) {
					ar[i] = ar[i - 1];
				}
				ar[1] = ele;
				ct = index == -1 ? ct + 1 : ct;
				return true;
			}
		}
		return false;
	}

	private int indexOf(E ele) {
		for (int i = 0; i < ct; i++) {
			if (ar[i].equals(ele)) {
				return i;
			}
		}
		return -1;
	}

}
