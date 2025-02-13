package ex3;

public interface DequeI<E> {
    /**
     * adds en entry at the front of the deque.
     */
    void addFirst(E entry);

    /**
     * adds an entry at the back of the deque.
     */
    void addLast(E entry);

    /**
     * removes and returns the entry at the front of the deque.
     */
    E removeFirst();

    /**
     * removes and returns the entry at the back of the deque.
     */
    E removeLast();

    /**
     * returns the entry at the front of the deque.
     */
    E getFirst();

    /**
     * returns the entry at the back of the deque.
     */
    E getLast();

    /**
     * returns true if the deque is empty.
     */
    boolean isEmpty();

    /**
     * removes all entries from the deque.
     */
    void clear();

    /**
     * returns the number of entries in the deque.
     */
    int size();
}
