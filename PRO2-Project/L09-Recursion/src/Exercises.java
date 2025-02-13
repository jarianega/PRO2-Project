import javax.swing.*;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class Exercises {

    // Exercise 0
    public static int evenNumbersCount(List<Integer> list){
        return evenNumbersCountHelper(list,0);
    }

    private static int evenNumbersCountHelper(List<Integer> list, int index){
        if(index == list.size()){
            return 0;
        }
        int subSetResult = evenNumbersCountHelper(list, index + 1);
        if(list.get(index) % 2 == 0){
            return subSetResult + 1;
        }
        else{
            return subSetResult;
        }
    }

    // Exercise 1
    public int binomial(int n, int m){
        if(m == 0 || m == n){
            return 1;
        }
        return binomial(n-1, m) + binomial(n-1, m-1);
    }

    // Exercise 2
    public boolean isPalindrome(String s){
        if(s.length() <= 1){
            return true;
        }
        boolean areFirstAndLastLettersEqual = s.charAt(0) == s.charAt(s.length() - 1);
        return areFirstAndLastLettersEqual && isPalindrome(s.substring(1, s.length() - 2));
    }

    // Exercise 3.1
    // no3 = 5 + 1 + 3 * 2 = 12
    // no4 = 2 * 1 - 12 = -9
    // no5 = -9 + 12 + 3 * 5 = 18
    // no6 = 2 * 12 - 18 = 6

    // Exercise 3.2
    public int calcNo(int n){
        if(n == 0){
            return 2;
        }
        if(n == 1){
            return 1;
        }
        if(n == 2){
            return 5;
        }

        if(n % 2 == 0){
            return 2 * calcNo(n-3) - calcNo(n-1);
        }
        else {
            return calcNo(n-1) + calcNo(n-2) + 3 * calcNo(n-3);
        }
    }

    // Exercise 3.3
    public int calcNoIterative(int n){
        ArrayList<Integer> results = new ArrayList<>();
        results.add(2);
        results.add(1);
        results.add(5);

        for(int i = 3; i < n+1; i++){
            int result;
            if(n % 2 == 0){
                result = 2 * results.get(i-3) - results.get(i-1);
            }
            else{
                result = results.get(i-1) + results.get(i-2) + 3 * results.get(i-3);

            }
            results.add(i, result);
        }

        return results.get(n);
    }

    // Exercise 4
    public void printAnagrams(String prefix, String word){
    }
}
