package ex3;

import ex1abc2.DoubleLinkedQueue;

import java.util.NoSuchElementException;

public class DoubleLinkedDeque<E> implements DequeI<E> {
    private Node header;
    private Node trailer;

    public DoubleLinkedDeque(){
        header = null;
        trailer = null;
    }
    @Override
    public void addFirst(E entry) {
        Node newNode = new Node(entry);
        if(isEmpty()){
            header = newNode;
            trailer = newNode;
        } else {
            header.prev = newNode;
        }
        newNode.next = header;
        header = newNode;
    }

    @Override
    public void addLast(E entry) {
        Node newNode = new Node(entry);
        if(isEmpty()){
            header = newNode;
            trailer = newNode;
        } else {
            trailer.next = newNode;
        }
        newNode.prev = trailer;
        trailer = newNode;
    }

    @Override
    public E removeFirst() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        header.next.next.prev = header;
        header = header.next;
        return header.entry;
    }

    @Override
    public E removeLast() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        trailer.prev.prev.next = trailer;
        trailer = trailer.prev;
        return trailer.entry;
    }

    @Override
    public E getFirst() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return header.entry;
    }

    @Override
    public E getLast() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return trailer.entry;
    }

    @Override
    public boolean isEmpty() {
        return header == null && trailer == null;
    }

    @Override
    public void clear() {
        header = null;
        trailer = null;
    }

    @Override
    public int size() {
        int size = 0;
        Node node = header;
        while (node != null) {
            size++;
            node = node.next;
        }
        return size;
    }

    @Override
    public String toString() {
        StringBuilder entries = new StringBuilder();
        Node node = header;
        while (node != null) {
            entries.append(node);
            entries.append("\n");
            node = node.next;
        }
        return entries.toString();
    }

    private class Node{
        private final E entry;
        private Node prev;
        private Node next;

        public Node(E entry) {
            this.entry = entry;
        }

        @Override
        public String toString() {
            return entry.toString();
        }
    }
}
