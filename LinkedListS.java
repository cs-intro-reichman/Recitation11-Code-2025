public class LinkedListS {
    private NodeS first;
    private int size;

    /// FROM RECITATION 10 ///
    /** Constructs an empty list. */
    public LinkedListS() {
        this.first = null;
        this.size = 0;
    }

    /** Inserts the given element at the beginning of this list */
    public void addFirst(String elem) {
        NodeS newNode = new NodeS(elem);
        newNode.next = this.first;
        this.first = newNode;
        this.size++;
    }

    /** Inserts the given element at the end of this list */
    public void addLast(String elem) {
        NodeS cur = this.first;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = new NodeS(elem);
        this.size++;
    }

    /** Returns the first
     * location of the element in this list, or -1 is no such element. */
    public int indexOf(String e) {
        if (!this.contains(e)) {
            return -1;
        }
        return this.indexOf(e, this.first);
    }

    private int indexOf(String e, NodeS current) {
        if (current.data.equals(e)) {
            return 0;
        }
        return 1 + this.indexOf(e, current.next);
    }

    /** Returns the data at the specified position in this list. */
    public String getData(int index) {
        if (this.size == 0) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        if (index >= this.size || index < 0) {
            throw new IndexOutOfBoundsException("Illegal index " + index);
        }
        NodeS current = this.first;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public boolean removeAtIndex(int index) {
        if (index < 0 || index >= this.size || this.first == null) {
            // Index out of bounds or list is empty
            return false;
        }

        if (index == 0) {
            this.first = this.first.next; // Remove first
            this.size--;
            return true;
        }
        // Traverse the list to find the node at the given index
        NodeS prev = null;
        NodeS current = this.first;
        for (int i = 0; i < index; i++) {
            prev = current;
            current = current.next;
        }

        // Remove the node at the given index
        prev.next = current.next;
        this.size--; // Decrease the size of the list
        return true;
    }

    // Alternative solution for removeAtIndex
    public boolean removeAtIndex1(int index) {
        if (index < 0 || index >= this.size || this.first == null) {
            // Index out of bounds or list is empty
            return false;
        }

        if (index == 0) {
            this.first = this.first.next; // Remove first
            this.size--;
            return true;
        }
        // Traverse the list to find the node at the given index
        NodeS current = this.first;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        // Remove the node at the given index
        try {
            current.next = current.next.next;
        } catch (NullPointerException e) {
            current.next = null;
        }

        this.size--; // Decrease the size of the list
        return true;
    }

    public boolean contains(String e) {
        return this.contains(e, this.first);
    }

    private boolean contains(String e, NodeS current) {
        if (current == null) {
            return false;
        }
        if (current.data.equals(e)) {
            return true;
        }
        return this.contains(e, current.next);
    }

    public String[] toArray() {
        String[] arr = new String[this.size];
        NodeS cur = this.first;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cur.data;
            cur = cur.next;
        }
        return arr;
    }

    public void add(int index, String e) {
        if (index < 0 || index > this.size) {
            throw new IndexOutOfBoundsException("Illegal index " + index);
        }

        if (index == 0) {
            this.addFirst(e); // adds to first
            return;
        }

        if (index == this.size) {
            this.addLast(e); // adds to last
            return;
        }

        NodeS insert = new NodeS(e);
        NodeS prev = null;
        NodeS current = this.first;
        for (int i = 0; i < index; i++) {
            prev = current;
            current = current.next;
        }
        prev.next = insert;
        insert.next = current;
        this.size++;
    }

    public LinkedListS reverse() {
        NodeS cur = this.first;
        LinkedListS rev = new LinkedListS();
        while (cur != null) {
            rev.addFirst(cur.data);
            cur = cur.next;
        }
        return rev;
    }

    public LinkedListS subList(int start, int end) {
        if (start < 0 || end >= this.size || start > end) {
            throw new IllegalArgumentException("Invalid parameters: start=" + start + ", end=" + end);
        }
        NodeS cur = this.first;
        LinkedListS sub = new LinkedListS();
        for (int i = 0; i < this.size; i++) {
            if (start <= i && i < end) {
                sub.addLast(cur.data);
            }
            cur = cur.next;
        }
        return sub;
    }

    public LinkedListS subListEfficient(int start, int end) {
        if (start < 0 || end > this.size || start > end) {
            throw new IllegalArgumentException("Invalid parameters: start=" + start + ", end=" + end);
        }
        NodeS cur = this.first;
        LinkedListS sub = new LinkedListS();
        for (int i = 0; i < this.size; i++) {
            if (start <= i && i < end) {
                sub.addFirst(cur.data);
            }
            cur = cur.next;
        }
        return sub.reverse();
    }


    /// END FROM RECITATION 10 ///
    /// RECITATION 11 METHODS BELOW ///

    public boolean equals(LinkedListS other) {
        if (this.size != other.size) {
            return false;
        }
        NodeS cur1 = this.first;
        NodeS cur2 = other.first;
        while (cur1 != null) {
            if (!cur1.data.equals(cur2.data)) {
                return false;
            }
            cur1 = cur1.next;
            cur2 = cur2.next;
        }
        return true;

    }

    public ListIteratorS iterator() {
        return new ListIteratorS(this.first);
    }

    public int badLastIndexOf(String e) {
        int lastIndex = -1;
        int index = 0;
        ListIteratorS it = this.iterator();
        while (it.hasNext()) {
            if (it.next().equals(e)) {
                lastIndex = index;            	
            }
            it.next();

            index++;
        }         
        return lastIndex;
     }
    
     public int lastIndexOf(String e) {
        int lastIndex = -1;
        int index = 0;
        ListIteratorS it = this.iterator();
        while (it.hasNext()) {
            String current = it.next();
            if (current.equals(e)) {
                lastIndex = index;            	
            }
            index++;
        }         
        return lastIndex;
     }

     public void addLexicographicOrder(String data) {
        if (this.first == null || this.first.data.compareTo(data) >= 0) {
            this.addFirst(data);
            return;
        }
        NodeS newElem = new NodeS(data);
        NodeS prev = null;
        NodeS current = this.first;
        while (current != null && current.data.compareTo(data) < 0) {
            prev = current;
            current = current.next;
        }
        newElem.next = current;
        prev.next = newElem;
        this.size++;
    }
 
    public boolean isEmpty() {
        return this.size == 0;
    }

    public LinkedListS sortList() {
        if (this.isEmpty()) { // true if this.size == 0;
            return new LinkedListS();
        }
        LinkedListS sorted = new LinkedListS();
        NodeS cur = this.first;
        while (cur != null) {   
            sorted.addLexicographicOrder(cur.data);
            cur = cur.next;
        }
        return sorted;
    }

    public LinkedListS removeDuplicates() {
        if (this.isEmpty()) {
            return new LinkedListS();
        }
        LinkedListS result = new LinkedListS();
        NodeS current = this.first;
        while (current != null) {
            if (!result.contains(current.data)) {
                result.addLast(current.data); // Add to the end to preserve order
            }
            current = current.next;
        }
        return result.reverse();
    }

    public boolean palindrome() {
        return this.equals(this.reverse());
    }

    public boolean equalsUnsorted(LinkedListS other) {
        return this.sortList().equals(other.sortList());
    }

    public boolean equalsUnsortedNoDups(LinkedListS other) {
        return this.removeDuplicates().sortList().equals(other.removeDuplicates().sortList());
    }

    public LinkedListS dropThree() {
        return dropThree(this.first, 0, new LinkedListS()).reverse();
    }
 
    private LinkedListS dropThree(NodeS cur, int counter, LinkedListS result) {
        if (cur == null) {
            return result;
        }
        if (counter != 2) {
            result.addFirst(cur.data);
        }
        return dropThree(cur.next, (counter + 1) % 3, result);
 
    }
 

 
 
 
    
    
}
