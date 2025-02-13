package ex3student;

import ex2student.HashSetSC;

import java.util.HashMap;
import java.util.HashSet;

/**
 * HashSetLP implements a hash set using linear probing.
 * Note: null is not allowed as an element in the set.
 */
public class HashSetLP<E> {
    // the hash table
    private E[] table;
    // the number of elements in the hash set
    private int size;
    // the special value used to mark an earlier occupied entry as free
    @SuppressWarnings("unchecked")
    private final E deleted = (E) new Object();

    /**
     * Create a new HashSetLP with the given table length.
     */
    public HashSetLP(int tableLength) {
        @SuppressWarnings("unchecked")
        E[] emptyTable = (E[]) new Object[tableLength];
        table = emptyTable;
        size = 0;
    }

    private int hash(E element, int i) {
        int h = element.hashCode();
        if (h < 0) h = -h;
        h = (h + i) % table.length;
        return h;
    }

    /**
     * Return true, if element is in the set.
     */
    public boolean contains(E element) {
        int i = 0;
        boolean found = false;
        HashSet<Integer> seenIndexes = new HashSet<>();

        while(!found){
            int index = hash(element, i);
            if(table[index] == null){
                return false;
            }
            if(table[index] == element){
                found = true;
            } else {
                if(seenIndexes.contains(index)){
                    return false;
                }
                seenIndexes.add(index);
                i++;
            }
        }
        return true;
    }

    /**
     * Add element to the set.
     * Returns true, if the element is added to the set.
     * Throw IllegalArgumentException, if element is null.
     */
    public boolean add(E element) {
        if(element == null){
            throw new IllegalArgumentException();
        }

        int i = 0;
        int index = hash(element,i);

        while(table[index] != null || table[index] != element){
            index = hash(element, ++i);
        }

        table[index] = element;
        return true;
    }

    /**
     * Remove element from the set.
     * Returns true, if the element is removed from the set.
     */
    public boolean remove(E element) {
        int i = 0;
        int index = hash(element,i);

        if(table[index] == null){
            return false;
        }

        while(table[index] != null && table[index] != element){
            index = hash(element, ++i);
        }

        table[index] = null;
        return true;
    }

    /**
     * Return the number of elements in the set.
     */
    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder tableStringBuilder = new StringBuilder();

        for(E element : table){
            tableStringBuilder.append(element.toString());
        }

        return tableStringBuilder.toString();
    }
}
