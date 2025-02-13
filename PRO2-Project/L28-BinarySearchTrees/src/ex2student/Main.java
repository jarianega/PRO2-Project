package ex2student;

public class Main {
    public static void main(String[] args) {
        BSTreeSet<Integer> treeSet = new BSTreeSet<>();

        treeSet.add(45);
        treeSet.add(22);
        treeSet.add(77);
        treeSet.add(11);
        treeSet.add(15);
        treeSet.add(25);
        treeSet.add(30);
        treeSet.add(88);
        treeSet.add(90);

        System.out.println("Tree set: " + treeSet);

        System.out.println("Contains 77? " + treeSet.contains(77));
        System.out.println("Contains 35? " + treeSet.contains(35));

        System.out.println("Max: " + treeSet.max());

        System.out.println("Min removed: " + treeSet.removeMin());

        System.out.println("Tree set: " + treeSet);
    }
}
