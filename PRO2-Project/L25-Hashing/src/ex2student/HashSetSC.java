package ex2student;

/**
 * HashSetSC implements a hash set using separate chaining.
 * Note: null is not allowed as an element in the set.
 */
public class HashSetSC<E> {
    // the hash table where each entry contains a collection of elements with the same hash value
    // collections are implemented as a single linked lists
    private Node<E>[] table;
    // the number of elements in the hash set
    private int size;

    /**
     * Create a new HashSetSC with the given table length.
     * Note: The table length must be a prime number.
     */
    public HashSetSC(int tableLength) {
        @SuppressWarnings("unchecked")
        Node<E>[] emptyTable = (Node<E>[]) new Node[tableLength];
        table = emptyTable;
        size = 0;
    }

    private int hash(E element) {
        int h = element.hashCode();
        if (h < 0) h = -h;
        h = h % table.length;
        return h;
    }

    /**
     * Return true, if element is in the set.
     */
    public boolean contains(E element) {
        int index = hash(element);
        Node<E> node = table[index];
        while (node != null) {
            if (node.data == element) {
                return true;
            }
            node = node.next;
        }
        return false;
    }

    /**
     * Add element to this set.
     * Return true, if the element is added to the set.
     * Throw IllegalArgumentException, if element is null.
     */
    public boolean add(E element) {
        int index = hash(element);
        Node<E> newNode = new Node<>(element);
        Node<E> node = table[index];

        if (node == null) {
            table[index] = newNode;
            return true;
        } else if (node.data == element) {
            return false;
        }

        while (node.next != null) {
            if (node.next.data == element) {
                return false;
            }
            node = node.next;
        }

        node.next = newNode;
        return true;
    }

    /**
     * Remove element from the set.
     * Return true, if the element is removed from the set.
     */
    public boolean remove(E element) {
        int index = hash(element);
        Node<E> node = table[index];

        if (node.data == element && node.next == null) {
            table[index] = null;
            return true;
        }

        while (node.next != null) {
            if (node.next.data == element) {
                node.next = node.next.next;
                return true;
            }
            node = node.next;
        }
        return false;
    }

    /**
     * Return the number of elements in this set.
     */
    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder nodesStringBuilder = new StringBuilder();

        for(Node<E> node : table){
            nodesStringBuilder
                    .append(node.data.toString());
            while (node.next != null){
                nodesStringBuilder
                        .append("next: ")
                        .append(node.next.toString());
            }
        }

        return nodesStringBuilder.toString();
    }

    //-------------------------------------------------------------------------

    private static class Node<T> {
        private final T data;
        private Node<T> next;

        public Node(T data) {
            this.data = data;
        }
    }
}
