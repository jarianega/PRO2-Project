package observer_ex3student;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Salesman implements BookObserver {
    private final String name;

    public Salesman(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void update(Book book) {
        Set<Book> bookSet = new HashSet<>();

        for (Customer customer : book.getCustomers()) {
            for (Book b : customer.getBooks()) {
                if (!b.getTitle().equals(book.getTitle())) {
                    bookSet.add(b);
                }
            }
        }

        System.out.println("List of books bought by customers, that also bought the sold book: " + bookSet);
    }
}
