public class ListIterExample {
    public static void main(String[] args) {
        
    }

    public static int sumProductsList(LinkedListTwoData list) {
        ListIteratorTwoData iter = list.iterator();
        int sum = 0;
        while (iter.hasNext()) {
            NodeTwoData node = iter.next();
            sum += node.counter;
        }
        return sum;
    }

    public static int sumLenList(LinkedListS list) {
        ListIteratorS iter = list.iterator();
        int count = 0;
        while (iter.hasNext()) {
            String str = iter.next();
            count += str.length();
        }
        return count;
    }

    
}
