package collection.linkedlist;

public class Node<E> {

	E val;
	Node<E> next;
	Node<E> prev;

	public Node() {

	}

	public Node(E val, Node<E> next, Node<E> pre) {
		super();
		this.val = val;
		this.next = next;
		this.prev = prev;
	}

	public String toString() {
		return " " + val;
	}
	
	
}
