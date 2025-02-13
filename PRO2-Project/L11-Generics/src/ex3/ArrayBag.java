package ex3;

import java.util.ArrayList;

public class ArrayBag<E> implements Bag<E> {
    // the array to hold the items
    private final E[] items;
    // current number of items in the bag,
    // items are at index 0..size-1
    private int size;

    /**
     * Create a bag with the given capacity.
     */
    public ArrayBag(int capacity) {
        @SuppressWarnings("unchecked")
        E[] empty = (E[]) new Object[capacity];
        items = empty;
        size = 0;
    }

    /**
     * Create a bag with capacity 10.
     */
    public ArrayBag() {
        this(10);
    }

    @Override
    public int getCurrentSize() {
        return size;
    }

    @Override
    public boolean isFull() {
        return size == items.length;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean add(E newEntry) {
        if (isFull()) {
            return false;
        } else {
            items[getCurrentSize()] = newEntry;
            size++;
            return true;
        }
    }

    @Override
    public E remove() {
        if (isEmpty()) {
            return null;
        } else {
            E item = items[getCurrentSize() - 1];
            items[getCurrentSize() - 1] = null;
            size--;
            return item;
        }
    }

    @Override
    public boolean remove(E anEntry) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] == anEntry) {
                items[i] = items[getCurrentSize()];
                remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public void clear() {
        for (int i = 0; i < items.length; i++) {
            items[i] = null;
        }
        size = 0;
    }

    @Override
    public int getFrequencyOf(E anEntry) {
        int count = 0;
        for (E e : items) {
            if (e.equals(anEntry)) {
                count++;
            }
        }
        return count;
    }

    @Override
    public boolean contains(E anEntry) {
        for (E e : items) {
            if (e.equals(anEntry)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public E[] toArray() {
        @SuppressWarnings("unchecked")
        E[] array = (E[]) new Object[getCurrentSize()];
        for (int i = 0; i < getCurrentSize(); i++) {
            if(items[i] != null){
                array[i] = items[i];
            }
        }
        return array;
    }
}
