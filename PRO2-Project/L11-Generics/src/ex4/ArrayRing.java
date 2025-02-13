package ex4;

import java.util.ArrayList;

public class ArrayRing<E> implements Ring<E> {
    private final ArrayList<E> items = new ArrayList<>();
    private int position;

    @Override
    public void advance() {
        if (isEmpty()) {
            return;
        }
        position++;
        if (position >= size()) {
            position = 0;
        }
    }

    @Override
    public E getCurrentItem() {
        if (isEmpty()) {
            throw new EmptyRingException();
        }
        return items.get(position);
    }

    @Override
    public void add(E item) {
        if (isEmpty()) {
            items.add(item);
        } else {
            items.add(position++, item);
        }
    }

    @Override
    public boolean removeItem(E item) {
        int index = items.indexOf(item);
        if (index < position) {
            position--;
        } else if (index == position && index == size() - 1) {
            position = 0;
        }
        return items.remove(item);
    }

    @Override
    public E removeCurrentItem() {
        if (isEmpty()) {
            throw new EmptyRingException();
        }
        E currentItem = getCurrentItem();
        removeItem(currentItem);
        return currentItem;
    }

    @Override
    public int size() {
        return items.size();
    }

    @Override
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
