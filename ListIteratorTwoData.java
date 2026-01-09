public class ListIteratorTwoData {
    // current position in the list (cursor)
    NodeTwoData current;

    /** Constructs a list iterator,
     *  starting at the given node */
    public ListIteratorTwoData(NodeTwoData cur) {
        this.current = cur;
    }

    /** Checks if this iterator has more
     *  nodes to process */
    public boolean hasNext() {
        return (this.current != null);
    }

    /** Returns the current element in the list
     * and advances the cursor */
    public NodeTwoData next() {
        NodeTwoData toReturn = this.current;
        this.current = this.current.next;
        return toReturn;
    }
}
