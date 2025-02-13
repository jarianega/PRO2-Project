package ex3;

public class Ex3 {
    public static void main(String[] args) {
        DequeI<String> deque = new DoubleLinkedDeque<>();
        // DequeI<String> deque = new CircularArrayDeque<>();
        deque.addFirst("Tom");
        deque.addFirst("Diana");
        deque.addLast("Harry");
        deque.addFirst("Thomas");
        deque.addLast("Bob");
        deque.addLast("Brian");
        System.out.println(deque);
        System.out.println(deque.size());
        System.out.println();

        deque.removeFirst();
        System.out.println(deque);

        System.out.println(deque.getFirst());
        System.out.println(deque.getLast());
        System.out.println();

        System.out.println(deque.isEmpty());
        deque.clear();
        System.out.println(deque.isEmpty());
        System.out.println(deque.size());
        deque.addLast("Tom");
        System.out.println(deque.size());
    }
}

