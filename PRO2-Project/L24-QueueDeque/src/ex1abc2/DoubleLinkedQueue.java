package ex1abc2;

import java.awt.*;
import java.util.NoSuchElementException;

public class DoubleLinkedQueue<E> implements QueueI<E> {
    private Node header;
    private Node trailer;

    public DoubleLinkedQueue(){
        header = null;
        trailer = null;
    }

    @Override
    public void add(E entry) {
        Node newNode = new Node(entry);
        if(isEmpty()){
            header = newNode;
        } else {
            trailer.next = newNode;
        }
        newNode.prev = trailer;
        trailer = newNode;
    }

    @Override
    public E remove() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        header.next.next.prev = header;
        header = header.next;
        return header.entry;
    }

    @Override
    public E element() {
        if(isEmpty()){
            throw new NoSuchElementException();
        }
        return header.entry;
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

    private class Node {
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
