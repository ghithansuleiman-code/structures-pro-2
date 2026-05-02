package application;

public class DNode<T extends Comparable<T>> implements Comparable<DNode<T>> {

	T data;
	DNode<T> next;
	DNode<T> prev;

	public DNode(T data) {
		this.data = data;
		this.next = null;
		this.prev = null;

	}

	@Override
	public int compareTo(DNode<T> o) {
		// TODO Auto-generated method stub
		return this.data.compareTo(o.data);
	}
}
