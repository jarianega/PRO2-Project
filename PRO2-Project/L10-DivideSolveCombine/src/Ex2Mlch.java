import java.util.ArrayList;
import java.util.Arrays;

public class Ex2Mlch {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        System.out.printf("Empty list:\n  count of zeroes in %s = %d\n", list, zeroCount(list));

        ArrayList<Integer> listOne = new ArrayList<>();
        listOne.add(5);
        System.out.printf("List with one element:\n  count of zeroes in %s = %d\n",
                listOne, zeroCount(listOne));

        listOne.remove(Integer.valueOf(5));
        listOne.add(0);
        System.out.printf("List with one element:\n  count of zeroes in %s = %d\n",
                listOne, zeroCount(listOne));

        ArrayList<Integer> listMany = new ArrayList<>(Arrays.asList(7, 0, 6, 9, 0, 11, 5, 0));
        System.out.printf("List with many elements:\n  count of zeroes in %s = %d", listMany,
                zeroCount(listMany));
    }

    /**
     * Returns the count of zeroes in the list.
     * Returns 0, if the list is empty.
     */
    public static int zeroCount(ArrayList<Integer> list) {
        if (list.size() == 0)
            return 0;
        else
            return zeroCount(list, 0, list.size() - 1);
    }

    // Pre: The list is not empty.
    // Pre: 0 <= low <= high <= list.size()-1
    private static int zeroCount(ArrayList<Integer> list, int low, int high) {
        if (low == high) {
            return list.get(low) == 0 ? 1 : 0;
        }
        else {
            int middle = (low + high) / 2;
            int count1 = zeroCount(list, low, middle);
            int count2 = zeroCount(list, middle + 1, high);
            return count1 + count2;
        }
    }
}
