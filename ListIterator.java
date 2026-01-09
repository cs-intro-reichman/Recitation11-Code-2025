/** Represents an iterator of a linked list. */
public class ListIterator {

    // current position in the list (cursor)
    Node current;

    /** Constructs a list iterator,
     *  starting at the given node */
    public ListIterator(Node cur) {
        this.current = cur;
    }

    /** Checks if this iterator has more
     *  nodes to process */
    public boolean hasNext() {
        return (this.current != null);
    }

    /** Returns the current element in the list
     * and advances the cursor */
    public int next() {
        Node toReturn = this.current;
        this.current = this.current.next;
        return toReturn.data;
    }
}
