package ex2Strategy;

public class Test {
    public static void main(String[] args) {
        Customer o1 = new Customer("navn1", 1);
        Customer o2 = new Customer("navn", 2);

        o1.setComparator(new CompareNames());
        System.out.println(o1.compareTo(o2));

        o1.setComparator(new CompareNumbers());
        System.out.println(o1.compareTo(o2));
    }
}
