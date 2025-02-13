package ex3student;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/**
 * BSTreeMap implements a sorted map, sorted according to the keys' natural ordering.
 * Keys in the map of type K must implement the Comparable<K> interface.
 * Note: Equal keys are not allowed in the map. Equality of two keys is
 * decided by the keys' compareTo() method.
 * Note: Keys must have a compareTo() method that is consistent with equals(),
 * that is, k1.compareTo(k2) == 0 <=> k1.equals(k2) == true.
 * Note: null is not allowed as a key or a value.
 */
public class BSTreeMap<K extends Comparable<K>, V> implements MapI<K, V> {
    // BSTreeMap is implemented as a binary search tree.

    private Node root;
    // number of pairs in the tree
    private int size;

    /**
     * Create an empty BSTreeSet.
     */
    public BSTreeMap() {
        root = null;
        size = 0;
    }

    //-------------------------------------------------------------------------

    // Return a NodePair consisting of the node
    // containing 'key' and the node's parent node.
    // If root contains 'key', node is root, and parent is null.
    // If no node contains 'key', node is null,
    // and parent is the node where 'key' would be added.
    // Pre: The tree is not empty.
    private NodePair findNodeAndParent(K key) {
        Node parent = null;
        Node node = root;
        boolean found = false;
        while (!found && node != null) {
            int d = key.compareTo(node.key);
            if (d == 0) {
                found = true;
            } else {
                parent = node;
                if (d < 0) {
                    node = node.left;
                } else {
                    node = node.right;
                }
            }
        }
        return new NodePair(node, parent);
    }

    private class NodePair {
        private Node node;
        private Node parent;

        public NodePair(Node node, Node parent) {
            this.node = node;
            this.parent = parent;
        }
    }

    //-------------------------------------------------------------------------

    /**
     * Return the value corresponding to the key 'key'.
     * Return null, if the key is not in the map.
     */
    @Override
    public V get(K key) {
        NodePair pair = findNodeAndParent(key);
        if (pair.node != null) {
            return pair.node.value;
        }
        return null;
    }

    /**
     * Insert a (key, value) pair in the map.
     * Return the old value, if the key was in the map before this insertion.
     * If not, return null.
     */
    @Override
    public V put(K key, V value) {
        if (root == null) {
            root = new Node(key, value);
            size++;
            return null;
        }

        NodePair pair = findNodeAndParent(key);
        int compare = key.compareTo(pair.parent.key);

        if (compare == 0) {
            return pair.parent.value;
        }

        Node newNode = new Node(key, value);
        newNode.left = pair.node != null ? pair.node.left : null;
        newNode.right = pair.node != null ? pair.node.right : null;

        if (compare < 0) {
            pair.parent.left = newNode;
        } else {
            pair.parent.right = newNode;
        }
        size++;
        return null;
    }

    /**
     * Remove the (key, value) pair with the key as key from the map.
     * Return the value, if the key was in the map before this removal.
     * If not, return null.
     */
    @Override
    public V remove(K key) {
        // guard: tree is empty
        if (root == null)
            return null;

        // look for node containing element
        NodePair pair = this.findNodeAndParent(key);
        Node toBeRemoved = pair.node;
        Node parent = pair.parent;

        // guard: element is not in the tree
        if (toBeRemoved == null)
            return null;

        if (toBeRemoved.left == null || toBeRemoved.right == null) {
            // one child is null (or both)

            // child is the not-null child of toBeRemoved (or null if both children are  null)
            Node child = (toBeRemoved.left != null) ? toBeRemoved.left : toBeRemoved.right;

            if (parent == null) {
                // toBeRemoved is the root
                root = child;
            } else if (parent.left == toBeRemoved) {
                parent.left = child;
            } else {
                parent.right = child;
            }
        } else {
            // both children of toBeRemoved are not null

            // find the smallest element of the right subtree
            Node parentOfSmallest = toBeRemoved;
            Node smallest = toBeRemoved.right;
            while (smallest.left != null) {
                parentOfSmallest = smallest;
                smallest = smallest.left;
            }
            // smallest now contains the smallest child in right subtree (and its left child is null)

            // move content of smallest to toBeRemoved, remove smallest
            toBeRemoved.key = smallest.key;
            if (parentOfSmallest == toBeRemoved) {
                parentOfSmallest.right = smallest.right;
            } else {
                parentOfSmallest.left = smallest.right;
            }
        }
        size--;
        return toBeRemoved.value;
    }

    /**
     * Return a set with all the keys in the map.
     */
    @Override
    public Set<K> keys() {
        Set<K> keySet = new LinkedHashSet<>();
        inorderKeySet(root, keySet);
        return keySet;
    }

    private void inorderKeySet(Node node, Set<K> keySet) {
        if (node.left != null) {
            inorderKeySet(node.left, keySet);
        }

        keySet.add(node.key);

        if (node.right != null) {
            inorderKeySet(node.right, keySet);
        }
    }

    /**
     * Return a list with all the values in the map.
     */
    @Override
    public List<V> values() {
        List<V> valueList = new LinkedList<>();
        inorderValues(root, valueList);
        return valueList;
    }

    private void inorderValues(Node node, List<V> valueList) {
        if (node.left != null) {
            inorderValues(node.left, valueList);
        }

        valueList.add(node.value);

        if (node.right != null) {
            inorderValues(node.right, valueList);
        }
    }

    /**
     * Return the number of (key,value)-pairs in the map.
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Return true on an empty map, false on a non-empty map.
     */
    @Override
    public boolean isEmpty() {
        return root == null;
    }

    //-------------------------------------------------------------------------

    /**
     * Return a string containing all elements in sorted order.
     */
    @Override
    public String toString() {
        if(root == null){
            return "Empty tree set";
        }
        return inorderPrint();
    }

    private String inorderPrint(){
        StringBuilder stringBuilder = new StringBuilder();
        inorderPrint(root, stringBuilder);
        return stringBuilder.toString();
    }

    private void inorderPrint(Node node, StringBuilder stringBuilder) {
        if (node.left != null) {
            inorderPrint(node.left, stringBuilder);
        }

        stringBuilder
                .append("(")
                .append(node.key)
                .append(", ")
                .append(node.value)
                .append(") ");

        if (node.right != null) {
            inorderPrint(node.right, stringBuilder);
        }
    }

    //-------------------------------------------------------------------------

    private class Node {
        private K key;
        private V value;
        private Node left;
        private Node right;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
            left = null;
            right = null;
        }
    }
}
