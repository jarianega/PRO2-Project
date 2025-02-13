package ex1abc2;

import java.util.NoSuchElementException;

public class ArrayQueue<E> implements QueueI<E> {
    private int front;
    private int back;
    private E[] entries;

    public ArrayQueue(int capacity) {
        @SuppressWarnings("unchecked")
        E[] temp = (E[]) new Object[capacity];
        entries = temp;
        front = -1;
        back = 0;
    }

    public ArrayQueue() {
        this(10);
    }

    @Override
    public void add(E entry) {
        if(isEmpty()){
            front = 0;
        } else if(back == entries.length){
            extendStackCapacity();
        }
        entries[back] = entry;
        back++;
    }

    private void extendStackCapacity() {
        @SuppressWarnings("unchecked")
        E[] temp = (E[]) new Object[entries.length * 2];
        System.arraycopy(entries, 0, temp, 0, entries.length);
        entries = temp;
    }

    @Override
    public E remove() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }

        E temp = entries[front];
        for(int i = 0; i < back; i++){
            entries[i] = entries[i+1];
        }
        back--;

        return temp;
    }

    @Override
    public E element() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return entries[front];
    }

    @Override
    public boolean isEmpty() {
        return front == -1 && back == 0;
    }

    @Override
    public void clear() {
        for(int i = 0; i < back; i++){
            entries[i] = null;
            front = -1;
            back = 0;
        }
    }

    @Override
    public int size() {
        return back;
    }

    @Override
    public String toString() {
        StringBuilder e = new StringBuilder();
        for(int i = 0; i < back; i++){
            e.append(entries[i]);
            e.append("\n");
        }
        return e.toString();
    }
}
