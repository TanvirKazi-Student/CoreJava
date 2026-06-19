package collection;

import java.util.Iterator;

public interface Collection<E> {

	boolean add(E o);
	boolean addAll(Collection<E> ar);
	boolean remove(E o);
	boolean removeAll(Collection<E> ar);
	boolean retainAll(Collection<E> ar);
	int size();
	void clear();
    boolean conatin(E o);
    boolean containAll(Collection<E> ar);
    boolean isEmpty();
    Object[] toArray();
    boolean equles();
    int hashCode();
    String toString();
    Iterator iterate();
    Iterator reverseIterate();
    
}
