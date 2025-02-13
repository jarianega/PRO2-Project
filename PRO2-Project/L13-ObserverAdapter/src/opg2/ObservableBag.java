package opg2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class ObservableBag implements Bag, Iterable<String> {
    private List<BagObserver> observers;
    private HashMap<String, Integer> bag;

    public ObservableBag() {
        observers = new ArrayList<BagObserver>();
        bag = new HashMap<>();
    }

    public void registerObserver(BagObserver o) {
        observers.add(o);
    }

    public void removeObserver(BagObserver o) {
        observers.remove(o);
    }

    public void notifyObservers(String s) {
        for (BagObserver observer : observers) {
            observer.update(s, getCount(s));
        }
    }

    @Override
    public void add(String s) {
        if (getCount(s) >= 1) {
            int oldValue = bag.get(s);
            bag.replace(s, oldValue, oldValue + 1);
        } else {
            bag.put(s, 1);
        }
        notifyObservers(s);
    }

    @Override
    public void remove(String s) {
        if (getCount(s) > 1) {
            int oldValue = bag.get(s);
            bag.replace(s, oldValue, oldValue - 1);
        } else {
            bag.remove(s);
        }
        notifyObservers(s);
    }


    @Override
    public int getCount(String s) {
        if (bag.containsKey(s)) {
            return bag.get(s);
        }
        return 0;
    }

    @Override
    public Iterator<String> iterator() {
        return bag.keySet().iterator();
    }

    @Override
    public void forEach(Consumer<? super String> action) {
        Iterable.super.forEach(action);
    }
}
