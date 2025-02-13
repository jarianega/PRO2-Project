package observer_ex3student;

public class TestApp {

    public static void main(String[] args) {
        Salesman salesman = new Salesman("salesman");
        Purchaser purchaser = new Purchaser("purchaser");

        Book b1 = new Book("Donald Duck");
        b1.registerObserver(salesman);
        b1.registerObserver(purchaser);

        purchaser.purchaseBook(b1, 6);
        System.out.println();

        Book b2 = new Book("Java");
        b2.registerObserver(salesman);
        b2.registerObserver(purchaser);

        purchaser.purchaseBook(b2, 8);
        System.out.println();

        Book b3 = new Book("Design Patterns");
        b3.registerObserver(salesman);
        b3.registerObserver(purchaser);

        purchaser.purchaseBook(b3, 10);
        System.out.println();

        Customer c1 = new Customer("Bob");
        Customer c2 = new Customer("Alice");
        Customer c3 = new Customer("Harry");

        //---------------------------------------------------------------------

        TestApp.makeSale(b1, c1);
        System.out.println();
        TestApp.makeSale(b1, c2);
        System.out.println();
        TestApp.makeSale(b1, c3);
        System.out.println();

        TestApp.makeSale(b2, c1);
        System.out.println();
        TestApp.makeSale(b2, c2);
        System.out.println();
        TestApp.makeSale(b2, c3);
        System.out.println();

        TestApp.makeSale(b3, c1);
        System.out.println();

        System.out.println(c1);
        System.out.println(c1.getBooks());
        System.out.println(c2);
        System.out.println(c2.getBooks());
        System.out.println(c3);
        System.out.println(c3.getBooks());
    }

    public static void makeSale(Book b, Customer c) {
        System.out.println("Sale: " + b + " sold to " + c.getName());
        b.addCustomer(c);
        b.decCount(1);
    }
}
