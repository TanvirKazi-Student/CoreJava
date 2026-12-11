package collection.list;

public class ArrayList {

	Object[] ar;
	int count = 0;
	int initialCap = ResizableArray.initialCap;

	// Constructs an empty list with an initial capacity of ten.
	public ArrayList() {
		ar = new Object[initialCap];
	}

	// Constructs an empty list with the specified initial capacity.
	public ArrayList(int initialCapacity) {
		this.initialCap = initialCapacity;
		ar = new Object[initialCap];
	}

	public boolean add(Object o) {
		if (count < ar.length * ResizableArray.loadFactor) {
			ar[count] = o;
			count++;
		} else {
			Object[] temp = new Object[ar.length * 2];
			for (int i = 0; i < count; i++) {
				temp[i] = ar[i];
			}
			ar = temp;
			ar[count] = o;
			count++;
		}
		return true;
	}

	public String toString() {
		String op = "[";
		for (int i = 0; i < count; i++) {
			if (i < count - 1) {
				op = op + ar[i] + ",";
			} else {
				op = op + ar[i];
			}
		}
		return op + "]";
	}

	public boolean add(int index, Object o) {
		if (index <= count) {
			if (count + 1 < ar.length * ResizableArray.loadFactor) {
				rightShift(index);
				ar[index] = o;
				count++;
				return true;
			} else {
				Object[] temp = new Object[ar.length * 2];
				for (int i = 0; i < count + 1; i++) {
					if (i < index) {
						temp[i] = ar[i];
					} else if (i == index) {
						temp[i] = o;
					} else {
						temp[i] = ar[i - 1];
					}
					ar = temp;
					count++;
					return true;
				}
			}
		}
		throw new ArrayIndexOutOfBoundsException("Cant insert the element");
	}

	private void rightShift(int index) {
		for (int i = count; i > index; i--) {
			ar[i] = ar[i - 1];
		}

	}

	public boolean addAll(ResizableArray ar) {
		return false;
	}

	public boolean addAll(int index, ResizableArray ar) {
		return false;
	}

	public boolean remove(Object o) {
		int index = indexOf(o);
		if (index != -1) {
			leftShift(index);
			count--;
			return true;
		}
		return false;
	}

	private void leftShift(int index) {
		for (int i = index; i < count; i++) {
			ar[i] = ar[i + 1];
		}

	}

	private int indexOf(Object o) {
		for (int i = 0; i < count; i++) {
			if (ar[i].equals(o))
				return i;
		}
		return -1;
	}

	public Object remove(int index) {
		if (index < count) {
			leftShift(index);
			count--;
			return true;
		}
		return false;
	}

	public boolean contains(Object o) {
		return indexOf(o) != -1;
	}

	public int size() {
		return count;
	}

	public void clear() {
		for (int i = 0; i < count; i++) {
			ar[i] = null;
		}
		count = 0;

	}

	public boolean isEmpty() {
		return count == 0;
	}

	public boolean equals(Object o) {
		ArrayList a = (ArrayList) o;
		if (this.count == a.count) {
			for (int i = 0; i < count; i++) {
				if (!this.ar[i].equals(a.ar[i])) {
					return false;
				}
			}
		}
		return true;
	}

}
