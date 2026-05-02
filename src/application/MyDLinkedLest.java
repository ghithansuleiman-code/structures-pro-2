package application;

public class MyDLinkedLest<T extends Comparable<T>> implements Comparable<MyDLinkedLest<T>> {

	DNode<T> dummyHead;

	public MyDLinkedLest() {
		dummyHead = new DNode<>(null);
		dummyHead.next = dummyHead;
		dummyHead.prev = dummyHead;
	}

	public void add(T data) {
		DNode<T> newNode = new DNode<>(data);
		DNode<T> current = dummyHead.next;

		while (current != dummyHead && current.data.compareTo(data) < 0) {
			current = current.next;
		}

		newNode.next = current;
		newNode.prev = current.prev;
		current.prev.next = newNode;
		current.prev = newNode;
	}

	public void addList(MyDLinkedLest<T> list) {

		DNode<T> curr = list.dummyHead.next;
		while (curr != list.dummyHead) {
			add(curr.data);
			curr =curr.next;
		}

	}

	/*
	 * public void addFirst(T data) { DNode<T> newNode = new DNode<>(data); DNode<T>
	 * first = dummyHead.next;
	 * 
	 * newNode.next = first; newNode.prev = dummyHead; first.prev = newNode;
	 * dummyHead.next = newNode; }
	 * 
	 * public void addLast(T data) { DNode<T> newNode = new DNode<>(data); DNode<T>
	 * last = dummyHead.prev;
	 * 
	 * newNode.next = dummyHead; newNode.prev = last; last.next = newNode;
	 * dummyHead.prev = newNode; }
	 */

	public boolean find(T data) {
		DNode<T> current = dummyHead.next;
		while (current != dummyHead) {
			if (current.data.equals(data)) {
				return true;
			}
			current = current.next;
		}
		return false;
	}
	public DNode<T> findReturn(T data) {
		DNode<T> current = dummyHead.next;
		while (current != dummyHead) {
			if (current.data.equals(data)) {
				return current;
			}
			current = current.next;
		}
		return null;
	}
	

	public boolean findBackward(T data) {
		DNode<T> current = dummyHead.prev;
		while (current != dummyHead) {
			if (current.data.equals(data)) {
				return true;
			}

			current = current.prev;
		}
		return false;
	}

	public T delete(T data) {
		DNode<T> current = dummyHead.next;
		while (current != dummyHead) {
			if (current.data.equals(data)) {
				current.prev.next = current.next;
				current.next.prev = current.prev;
				System.out.println("don");
				return data;
			}

			current = current.next;
		}
		System.out.println("not founded");
		return null;
	}

	public void print() {
		DNode<T> current = dummyHead.next;
		System.out.print("Dummy Head <-> ");
		while (current != dummyHead) {
			System.out.print(current.data + " <-> ");
			current = current.next;
		}
		System.out.println("Dummy Head");
	}
	
	

	public void printBackward() {

		DNode<T> current = dummyHead.prev;
		System.out.print("Dummy Head <-> ");
		while (current != dummyHead) {
			System.out.print(current.data + " <-> ");
			current = current.prev;
		}
		System.out.println("Dummy Head (circular)");
	}

	public int length() {
		int count = 0;
		DNode<T> current = dummyHead.next;
		while (current != dummyHead) {
			count++;
			current = current.next;
		}
		return count;
	}
	
	@Override
	public String toString() {
		DNode<T> current = dummyHead.next;
		StringBuilder s=new StringBuilder();
		while (current != dummyHead) {
			s.append(current.data + ", ");
			current = current.next;
		}
		
		
		return s.toString();
	}

	public boolean isEmpty() {
		
		if(dummyHead.next==dummyHead&&dummyHead.prev==dummyHead) {
			return true;
		}
		
		return false;
	}
	
	@Override
	public int compareTo(MyDLinkedLest<T> o) {
		// TODO Auto-generated method stub
		return this.length()-o.length();
	}

}
