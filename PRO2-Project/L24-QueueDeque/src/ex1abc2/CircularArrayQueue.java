package ex1abc2;

import java.util.NoSuchElementException;

public class CircularArrayQueue<E> implements QueueI<E> {
    private int front;
    private int back;
    private E[] entries;

    public CircularArrayQueue(int capacity) {
        @SuppressWarnings("unchecked")
        E[] temp = (E[]) new Object[capacity];
        entries = temp;
        front = -1;
        back = 0;
    }

    public CircularArrayQueue() {
        this(10);
    }

    @Override
    public void add(E entry) {
        if (front == -1) {
            front = 0;
        } else if (back == front) {
            extendStackCapacity();
            back++;
        } else {
            back = (back + 1) % entries.length;
        }
        entries[back] = entry;
    }

    private void extendStackCapacity() {
        @SuppressWarnings("unchecked")
        E[] temp = (E[]) new Object[entries.length * 2];
        System.arraycopy(entries, 0, temp, 0, entries.length);
        entries = temp;
    }

    @Override
    public E remove() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }

        E temp = entries[front];

        if (front <= back) {
            for (int i = front; i < back; i++) {
                entries[i] = entries[i + 1];
            }
        } else {
            for (int i = front; i < entries.length; i++) {
                entries[i] = entries[i + 1];
            }
            for (int j = 0; j < back; j++) {
                entries[j] = entries[j + 1];
            }
        }
        back--;

        return temp;
    }

    @Override
    public E element() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return entries[front];
    }

    @Override
    public boolean isEmpty() {
        return front == -1 || front == back;
    }

    @Override
    public void clear() {
        for (int i = 0; i < entries.length; i++) {
            entries[i] = null;
            front = -1;
            back = 0;
        }
    }

    @Override
    public int size() {
        int count = 0;
        for (int i = 0; i < entries.length; i++) {
            if (entries[i] != null) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        StringBuilder e = new StringBuilder();
        if (front <= back) {
            for (int i = front; i <= back; i++) {
                e.append(entries[i]);
                e.append("\n");
            }
        } else {
            for (int i = front; i <= entries.length; i++) {
                e.append(entries[i]);
                e.append("\n");
            }
            for (int j = 0; j <= back; j++) {
                e.append(entries[j]);
                e.append("\n");
            }
        }
        return e.toString();
    }
}
