package ex1student;

public class Main {
    public static void main(String[] args) {
        BinaryTree<Integer> t15 = new BinaryTree<>(15);
        BinaryTree<Integer> t11 = new BinaryTree<>(11, null, t15);
        BinaryTree<Integer> t25 = new BinaryTree<>(25);
        BinaryTree<Integer> t30 = new BinaryTree<>(30, t25, null);
        BinaryTree<Integer> t22 = new BinaryTree<>(22, t11, t30);
        BinaryTree<Integer> t88 = new BinaryTree<>(88);
        BinaryTree<Integer> t90 = new BinaryTree<>(90, t88, null);
        BinaryTree<Integer> t77 = new BinaryTree<>(77, null, t90);
        BinaryTree<Integer> binaryTree = new BinaryTree<>(45, t22, t77);

        System.out.println("Height: " + binaryTree.height());
        System.out.println("Size: " + binaryTree.size());
        System.out.println("Leaf count: " + binaryTree.leafCount());
        System.out.print("Preorder: ");
        binaryTree.preorder();
        System.out.println();
        System.out.print("Inorder: ");
        binaryTree.inorder();
        System.out.println();
        System.out.print("Postorder: ");
        binaryTree.postorder();
        System.out.println();
        System.out.print("Level order: ");
        binaryTree.levelOrder();
    }
}