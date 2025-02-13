package ex1;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UseMethodsWithHashSet {
    public static void main(String[] args) {

        Set<Integer> numbers = new HashSet<>();

        numbers.addAll(List.of(34, 12, 23, 45, 67, 34, 98));

        System.out.println(numbers);

        numbers.add(23);

        System.out.println(numbers);

        numbers.remove(67);

        System.out.println(numbers.contains(23));

        System.out.println(numbers.size());
    }
}
