public class Queue <E> {
    private NodeG<E> head;
    private NodeG<E> tail;
    private int size;

    public Queue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void enqueue(E data) {
        NodeG<E> newNode = new NodeG<>(data);
        if (this.head == null) {
            this.head = newNode;
        } else {
            this.tail.next = newNode;
        }
        this.tail = newNode;
        this.size++;
    }

    public E dequeue() {
        if (this.head == null) {
            return null;
            // Alternatively, you could throw an exception here
            // throw new IllegalStateException("Queue is empty");
        }
        E data = this.head.data;
        this.head = this.head.next;
        if (this.head == null) {
            this.tail = null;
        }
        this.size--;
        return data;
    }

    public E peek() {
        if (this.head == null) {
            return null;
        }
        return this.head.data;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }


	public String toString() {
		if (this.size == 0) {
			return "[]";
		}
		StringBuilder sb = new StringBuilder();
		sb.append("[");
		NodeG<E> current = this.head;
		while (current.next != null) {
			sb.append(current.data + ", ");
			current = current.next;
		}
		sb.append(current.data + "]");
		return sb.toString();
	}

}
