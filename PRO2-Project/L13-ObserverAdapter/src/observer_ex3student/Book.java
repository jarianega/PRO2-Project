package observer_ex3student;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private List<BookObserver> observers = new ArrayList<>();
    private final String title;
    private int count;
    private ArrayList<Customer> customers = new ArrayList<>();

    public Book(String title) {
        this.title = title;
        this.count = 0;
    }

    public String getTitle() {
        return title;
    }

    public int getCount() {
        return count;
    }

    public void incCount(int amount) {
        count += amount;
        notifyObservers();
    }

    public void decCount(int amount) {
        count -= amount;
        notifyObservers();
    }

    @Override
    public String toString() {
        return title + "(" + count + ")";
    }

    public void addCustomer(Customer customer){
        customers.add(customer);
        customer.addBook(this);
    }

    public void removeCustomer(Customer customer){
        customers.remove(customer);
        customer.removeBook(this);
    }

    public ArrayList<Customer> getCustomers() {
        return new ArrayList<>(customers);
    }

    public void registerObserver(BookObserver observer) { observers.add(observer);
    }

    public void removeObserver(BookObserver observer) { observers.remove(observer);
    }

    public void notifyObservers() {
        for(BookObserver observer : observers){
            observer.update(this);
        }
    }
}
