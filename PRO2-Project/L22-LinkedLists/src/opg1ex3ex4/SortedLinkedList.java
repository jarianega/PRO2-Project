package opg1ex3ex4;

import citysinglelinkedlist.CitySingleLinkedList;

public class SortedLinkedList {
    private Node first;

    public SortedLinkedList() {
        first = null;
    }

    /**
     * Add the element to the list.
     * The list is still sorted after the element is added.
     */
    public void add(String element) {
        Node node = first;
        while(node.getNext() != null && node.getData().compareTo(element) < 0){
            node = node.getNext();
        }
        Node newNode = new Node(element);
        newNode.setNext(node.getNext());
        node.setNext(newNode);
    }

    /**
     * Remove the last element from the list.
     * The list is still sorted after the element is removed.
     * Return true, if the element was removed, otherwise false.
     */
    public boolean removeLast() {
        Node node = first;
        while(node.getNext() != null && node.getNext().getNext() != null){
            node = node.getNext();
        }
        if (node.getNext() != null) {
            node.setNext(node.getNext().getNext());
            return true;
        }
        return false;
    }

    /**
     * Remove the first instance of the element from the list.
     * The list is still sorted after the element is removed.
     * Return true, if the element was removed, otherwise false.
     */
    public boolean remove(String element) {
        if (first == null)
            return false;

        if (first.getData().equals(element)) {
            first = first.getNext();
            return true;
        }

        // update node to reference the node BEFORE the node
        // containing the city (if such a node exists)
        Node node = first;
        while (node.getNext() != null && !node.getNext().getData().equals(element)) {
            node = node.getNext();
        }
        if (node.getNext() != null) {
            node.setNext(node.getNext().getNext());
            return true;
        }

        return false;
    }

    /**
     * Print all elements in alphabetical order.
     */
    public void printElements() {
        Node node = first;
        while(node.getNext() != null){
            System.out.println(node.getData());
            node = node.getNext();
        }
    }

    /**
     * Return the count of elements in the list.
     */
    public int count() {
        int count = 0;
        Node node = first;
        while(node.getNext() != null){
            count++;
            node = node.getNext();
        }
        return count;
    }

    /**
     * Add all elements in the given list to the current list.
     * The current list is still sorted after the elements are added.
     */
    public void addAll(SortedLinkedList list) {
        Node node = list.first;
        while(node.getNext() != null){
            add(node.getData());
            node = node.getNext();
        }
    }

    /**
     * Return the count of elements in the list.
     * Implement another version of count() that uses recursion instead of iteration.
     */
    public int countRecursive() {
        return countRecursive(first);
    }

    private int countRecursive(Node node){
        if(node == null){
            return 0;
        }
        return countRecursive(node.getNext()) + 1;
    }
}
