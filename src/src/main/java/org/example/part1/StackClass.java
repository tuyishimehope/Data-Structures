package org.example.part1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class StackClass {

    private final List<Character> leftBrackets = Arrays.asList('(', '{', '[', '<');
    private final List<Character> rightBrackets = Arrays.asList(')', '}', ']', '>');
    private ArrayList<Integer> stack = new ArrayList<>();

    public void reverseString(String str) {
        if (str == null || str.isEmpty()) throw new IllegalArgumentException();

        Stack<Character> stack = new Stack<>();
        for (char ch : str.toCharArray())
            stack.push(ch);

        StringBuffer reverse = new StringBuffer();
        for (int i = stack.size(); i > 0; i--) {
            reverse.append(stack.pop());
        }

        System.out.println(reverse.toString());
    }

    public boolean balancedExpression(String str) {
        Stack<Character> stack = new Stack<>();
        for (char ch : str.toCharArray()) {
            if (isLeftBracket(ch)) {
                stack.push(ch);
            }
            if (isRightBracket(ch)) {
                if (stack.isEmpty()) return false;
                Character top = stack.pop();
                if (!isBracketMatch(top, ch)) return false;
            }
        }
        if (stack.isEmpty())
            return true;

        return false;
    }

    private boolean isLeftBracket(char ch) {
        return leftBrackets.contains(ch);
    }

    private boolean isRightBracket(char ch) {
        return rightBrackets.contains(ch);
    }

    private boolean isBracketMatch(char left, char right) {
        return leftBrackets.indexOf(left) == rightBrackets.indexOf(right);
    }

    public void push(int value){
        stack.add(value);
    }

    public int pop(){
        return stack.removeLast();
    }

    public int peek(){
        return stack.getLast();
    }

    public boolean isEmpty(){
        return stack.isEmpty();
    }

    public void printStack(){
        System.out.println(stack);
    }
}
