package observer_ex3student;

import java.util.ArrayList;

public class Customer {
    private final String name;
    ArrayList<Book> books = new ArrayList<>();

    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }

    public void addBook(Book book){
        books.add(book);
    }

    public void removeBook(Book book){
        books.remove(book);
    }

    public ArrayList<Book> getBooks() {
        return new ArrayList<>(books);
    }
}
