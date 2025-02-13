package ex2Strategy;

import java.util.Comparator;

public class Customer implements Comparable<Customer> {
    private String name;
    private int number;
    private static Comparator<Customer> comparator;

    public Customer(String name, int number){
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public Comparator<Customer> getComparator(){
        return comparator;
    }

    public void setComparator(Comparator<Customer> comparator) {
        Customer.comparator = comparator;
    }

    @Override
    public String toString() {
        return name + " " + number;
    }

    @Override
    public int compareTo(Customer o) {
        return comparator.compare(this,o);
    }
}
