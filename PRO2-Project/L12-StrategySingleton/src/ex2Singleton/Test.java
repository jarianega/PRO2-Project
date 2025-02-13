package ex2Singleton;

public class Test {
    public static void main(String[] args) {
        System.out.println(Counter.getInstance().getValue());

        Counter.getInstance().count();
        System.out.println(Counter.getInstance().getValue());

        Counter.getInstance().times();
        System.out.println(Counter.getInstance().getValue());

        Counter.getInstance().zero();
        System.out.println(Counter.getInstance().getValue());
    }
}
