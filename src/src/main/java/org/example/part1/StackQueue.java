package org.example.part1;

import java.util.Stack;

public class StackQueue {
    Stack<Integer> stack = new Stack<Integer>();

    public void enQueue(int value){
     stack.addLast(value);
    }

    public int deQueue(){
        return (int) stack.removeFirst();
    }

    @Override
    public String toString() {
        return stack.toString();
    }
}
