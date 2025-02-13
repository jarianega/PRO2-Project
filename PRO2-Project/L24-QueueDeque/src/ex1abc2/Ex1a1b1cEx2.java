package ex1abc2;

public class Ex1a1b1cEx2 {
    public static void main(String[] args) {
        // QueueI<String> queue = new SingleLinkedQueue<>();
        QueueI<String> queue = new DoubleLinkedQueue<>();
        // QueueI<String> queue = new ArrayQueue<>();
        // QueueI<String> queue = new CircularArrayQueue<>();
        queue.add("Tom");
        queue.add("Diana");
        queue.add("Harry");
        queue.add("Thomas");
        queue.add("Bob");
        queue.add("Brian");
        System.out.println(queue);
        System.out.println(queue.size());
        System.out.println();

        queue.remove();
        System.out.println(queue);

        System.out.println(queue.element());
        System.out.println();

        System.out.println(queue.isEmpty());
        queue.clear();
        System.out.println(queue.isEmpty());
        System.out.println(queue.size());
        queue.add("Tom");
        System.out.println(queue.size());
    }
}
