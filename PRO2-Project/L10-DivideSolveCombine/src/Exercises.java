import java.util.ArrayList;
import java.util.List;

public class Exercises {

    // Exercise 1
    public int sum(List<Integer> list) {
        return sumHelper(list, 0, list.size() - 1);
    }

    private int sumHelper(List<Integer> list, int l, int h) {
        if (l == h) {
            return list.get(l);
        } else {
            int m = (l + h) / 2;
            int sum1 = sumHelper(list, l, m);
            int sum2 = sumHelper(list, m + 1, h);
            return sum1 + sum2;
        }
    }

    // Exercise 2
    public int zeroCount(List<Integer> list) {
        return zeroCountHelper(list, 0, list.size() - 1);
    }

    private int zeroCountHelper(List<Integer> list, int l, int h) {
        if (l == h) {
            return list.get(l) == 0 ? 1 : 0;
        } else {
            int m = (l + h) / 2;
            int count1 = zeroCountHelper(list, l, m);
            int count2 = zeroCountHelper(list, m + 1, h);
            return count1 + count2;
        }
    }

    // Exercise 3
    public void mergesort(ArrayList<Integer> list) {
        mergesort(list, 0, list.size() - 1);
    }

    private void mergesort(ArrayList<Integer> list, int l, int h) {
        if (l < h) {
            int m = (l + h) / 2;
            mergesort(list, l, m);
            mergesort(list, m + 1, h);
            merge(list, l, m, h);
        }
    }

    private void merge(ArrayList<Integer> list, int low, int middle, int high) {
        ArrayList<Integer> temp = new ArrayList<>();

        // <flet list[low..middle] og list[middle+1..high] over i
        // en ny liste (temp) ved en total fletning>
        // <list[low..high] = temp>
    }
}
