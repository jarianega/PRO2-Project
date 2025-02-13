package ex1student;

import java.util.LinkedList;
import java.util.Queue;

/**
 * BinaryTree models a binary tree.
 */
public class BinaryTree<E> {
    private Node root;

    /**
     * Create an empty binary tree.
     */
    public BinaryTree() {
        root = null;
    }

    /**
     * Create a binary tree with one node.
     */
    public BinaryTree(E rootData) {
        root = new Node(rootData);
    }

    /**
     * Create a BinaryTree with a root node, and
     * 'left' as left subtree and 'right' as right subtree.
     * Pre: 'left' != 'right'.
     * Note: 'left' and 'right' are nullable.
     */
    public BinaryTree(E rootData, BinaryTree<E> left, BinaryTree<E> right) {
        root = new Node(rootData);
        if (left != null) {
            root.left = left.root;
        }
        if (right != null) {
            root.right = right.root;
        }
    }

    //-------------------------------------------------------------------------

    /**
     * Return true if this tree is empty.
     */
    public boolean isEmpty() {
        return root.data == null;
    }

    /**
     * Return the data at the root of this tree.
     * Pre: The tree is not empty.
     */
    public E rootData() {
        return root.data;
    }

    /**
     * Return a reference to the left subtree of this tree.
     * Pre: The tree is not empty.
     * Note: Nullable return value.
     */
    public BinaryTree<E> left() {
        BinaryTree<E> leftTree = new BinaryTree<>();
        leftTree.root = root.left;

        return leftTree;
    }

    /**
     * Return a reference to the right subtree of this tree.
     * Pre: The tree is not empty.
     * Note: Nullable return value.
     */
    public BinaryTree<E> right() {
        BinaryTree<E> rightTree = new BinaryTree<>();
        rightTree.root = root.right;

        return rightTree;
    }

    public int height() {
        return height(root);
    }

    private int height(Node node) {
        int leftTreeHeight = node.left != null ? height(node.left) : 0;
        int rightTreeHeight = node.right != null ? height(node.right) : 0;
        return 1 + Math.max(leftTreeHeight, rightTreeHeight);
    }

    public int size() {
        return size(root);
    }

    private int size(Node node) {
        int leftTreeSize = node.left != null ? size(node.left) : 0;
        int rightTreeSize = node.right != null ? size(node.right) : 0;
        return 1 + leftTreeSize + rightTreeSize;
    }

    public int leafCount() {
        return leafCount(root);
    }

    private int leafCount(Node node) {
        int result = 0;
        if(node.left == null && node.right == null){
            result++;
        }
        int leftTreeLeafCount = node.left != null ? leafCount(node.left) : 0;
        int rightTreeLeafCount = node.right != null ? leafCount(node.right) : 0;
        return result + leftTreeLeafCount + rightTreeLeafCount;
    }

    public void preorder(){
        preorder(root);
    }

    private void preorder(Node node){
        System.out.print(node.data + " ");
        if(node.left != null){
            preorder(node.left);
        }
        if(node.right != null){
            preorder(node.right);
        }
    }

    public void inorder(){
        inorder(root);
    }

    private void inorder(Node node){
        if(node.left != null){
            inorder(node.left);
        }
        System.out.print(node.data + " ");
        if(node.right != null){
            inorder(node.right);
        }
    }

    public void postorder(){
        postorder(root);
    }

    private void postorder(Node node){
        if(node.left != null){
            postorder(node.left);
        }
        if(node.right != null){
            postorder(node.right);
        }
        System.out.print(node.data + " ");
    }

    public void levelOrder(){
        levelOrder(root);
    }

    private void levelOrder(Node node){
        Queue<Node> queue = new LinkedList<>();
    }

    //-------------------------------------------------------------------------

    private class Node {
        private E data;
        private Node left;
        private Node right;

        public Node(E data) {
            this.data = data;
            left = null;
            right = null;
        }
    }
}
