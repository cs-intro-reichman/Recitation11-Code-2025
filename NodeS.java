/** Represents a node in a linked list. A node has a value and a pointer
 * to another node. */
public class NodeS {

    String data;
    NodeS next;

    /** Constructs a node with the given data. The new node will point to
     * the given node (next). */
    NodeS(String data, NodeS next) {
        this.data = data;
        this.next = next;
    }

    /** Constructs a node with the given data. The new node will point
     * to null */
    NodeS(String data) {
        this(data, null);
    }
}
