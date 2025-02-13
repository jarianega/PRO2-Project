package opg3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));

        numbers.forEach(number -> System.out.println(number));

        Map<Integer, Integer> map = new HashMap<>();
        map.put(2,4);
        map.put(3,9);
        map.put(4, 16);
        map.put(5, 25);
        map.put(6,36);

        map.keySet().forEach(key -> System.out.printf("(%d,%d)%n", key, map.get(key)));
    }
}
