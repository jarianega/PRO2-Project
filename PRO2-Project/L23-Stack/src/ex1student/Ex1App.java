package ex1student;

import java.util.HashMap;

public class Ex1App {

    public static void main(String[] args) {
        StackI<String> s = new DequeStack<>();
        // StackI<String> s = new ArrayStack<>();
        // StackI<String> s = new LinkedStack<>();
        s.push("Tom");
        s.push("Diana");
        s.push("Harry");
        s.push("Thomas");
        s.push("Bob");
        s.push("Brian");
        System.out.println(s.peek());
        System.out.println(s.isEmpty() + " " + s.size());
        System.out.println();

        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
        System.out.println();

        System.out.println(s.isEmpty() + " " + s.size());
        System.out.println();

        // -------- test of reverse --------

        Integer[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        reverse(numbers);
        for (Integer number : numbers) {
            System.out.print(number + " ");
        }

        // -------- test of opg 2 --------

        System.out.println();
        System.out.println();
        System.out.println(hasMatchingBracketsAndParenthesis("(3+{5[99 {*}]}[23[{67}67]])"));
        System.out.println(hasMatchingBracketsAndParenthesis("(}){"));
    }

    public static <E> void reverse(E[] table) {
        // StackI<E> stack = new ArrayStack<E>(table.length);
        // StackI<E> stack = new LinkedStack<E>();
        StackI<E> stack = new DequeStack<>();
        for (E e : table) {
            stack.push(e);
        }
        int i = 0;
        while (!stack.isEmpty()) {
            table[i] = stack.pop();
            i++;
        }
    }

    // opg 2
    public static boolean hasMatchingBracketsAndParenthesis(String text) {
        StackI<Character> stack = new DequeStack<>();

        for (char letter : text.toCharArray()) {

            boolean isStartBracketOrParenthesis = getBracketOrParenthesisMap().containsKey(letter);
            boolean isEndBracketOrParenthesis = getBracketOrParenthesisMap().containsValue(letter);

            if (isStartBracketOrParenthesis) {
                stack.push(letter);
            } else if (isEndBracketOrParenthesis) {
                if (!isBracketOrParenthesisPair(stack.peek(), letter)) {
                    return false;
                }
                stack.pop();
            }
        }

        return true;
    }

    private static boolean isBracketOrParenthesisPair(char start, char end) {
        return getBracketOrParenthesisMap().get(start) == end;
    }

    private static HashMap<Character, Character> getBracketOrParenthesisMap() {
        HashMap<Character, Character> bracketOrParenthesisMap = new HashMap<>();
        bracketOrParenthesisMap.put('(', ')');
        bracketOrParenthesisMap.put('[', ']');
        bracketOrParenthesisMap.put('{', '}');
        return bracketOrParenthesisMap;
    }
}
