package ex2;

import java.util.HashSet;
import java.util.List;

public class App {
    public static void main(String[] args) {
        HashSet<Element> set1 = new HashSet<>(List.of(
                new Element(1),
                new Element(2),
                new Element(3)
        ));
        HashSet<Element> set2 = new HashSet<>(List.of(
                new Element(2),
                new Element(3),
                new Element(6)
        ));
        HashSet<Element> set3 = new HashSet<>(List.of(
                new Element(7),
                new Element(8),
                new Element(9)
        ));

        System.out.println(union(set1, set2));
        System.out.println(intersection(set1, set2));
        System.out.println(difference(set1, set2));
        System.out.println(addFirstTwoToThird(set1, set2, set3));
    }

    public static <E> HashSet<E> union(HashSet<E> set1, HashSet<E> set2){
        HashSet<E> result = new HashSet<>(set1);
        result.addAll(set2);
        return result;
    }

    public static <E extends Comparable<E>> HashSet<E> intersection(HashSet<E> set1, HashSet<E> set2){
        HashSet<E> result = new HashSet<>(set1);
        result.retainAll(set2);
//        for(E e1 : set1){
//            for(E e2 : set2){
//                if(e1.compareTo(e2) == 0){
//                    result.add(e1);
//                }
//            }
//        }
        return result;
    }

    public static <E extends Comparable<E>> HashSet<E> difference(HashSet<E> set1, HashSet<E> set2){
        HashSet<E> result = new HashSet<>(set1);
        for(E e1 : set1){
            for(E e2 : set2){
                if(e1.compareTo(e2) == 0){
                    result.remove(e1);
                }
            }
        }
        return result;
    }

    public static <E> HashSet<E> addFirstTwoToThird(HashSet<E> set1, HashSet<E> set2, HashSet<E> result){
        result.addAll(set1);
        result.addAll(set2);
        return result;
    }
}
