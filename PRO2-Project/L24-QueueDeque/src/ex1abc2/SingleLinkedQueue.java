package ex1abc2;

import java.util.NoSuchElementException;

public class SingleLinkedQueue<E> implements QueueI<E> {
	// first points to the node at the front of the queue
	// (= the first node in the singly-linked list)
	private Node first;

	// last points to the node at the back of the queue
	// (= the last node in the singly-linked list)
	private Node last;

	public SingleLinkedQueue() {
		first = null;
		last = null;
	}

	/**
	 * Add a new entry to the back of the queue.
	 */
	@Override
	public void add(E entry) {
		Node newNode = new Node(entry);
		if(isEmpty()){
			first = newNode;
		} else {
			last.next = newNode;
		}
		last = newNode;
	}

	/**
	 * Remove and return the entry at the front of the queue.
	 * Throw a NoSuchElementException(), if the queue is empty.
	 */
	@Override
	public E remove() {
		if(isEmpty()){
			throw new NoSuchElementException();
		}
		first = first.next;
		return first.entry;
	}

	/**
	 * Return the entry at the front of the queue.
	 * Throw a NoSuchElementException(), if the queue is empty.
	 */
	@Override
	public E element() {
		if(isEmpty()){
			throw new NoSuchElementException();
		}
		return first.entry;
	}

	/**
	 * Return true, if the queue is empty.
	 */
	@Override
	public boolean isEmpty() {
		return first == null && last == null;
	}

	/**
	 * Remove all entries from this queue.
	 */
	@Override
	public void clear() {
		first = null;
		last = null;
	}

	/**
	 * Return the number of elements in the queue.
	 */
	@Override
	public int size() {
		int size = 0;
		Node node = first;
		while (node != null) {
			size++;
			node = node.next;
		}
		return size;
	}

	@Override
	public String toString() {
		StringBuilder entries = new StringBuilder();
		Node node = first;
		while (node != null) {
			entries.append(node);
			entries.append("\n");
			node = node.next;
		}
		return entries.toString();
	}

	//-------------------------------------------------------------------------

	private class Node {
		private final E entry;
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
