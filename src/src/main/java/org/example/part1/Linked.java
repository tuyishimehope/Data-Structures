package org.example.part1;

import java.util.LinkedList;

public class Linked {
    public void LinkedListExample() {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.addFirst(0);
        list.addLast(6);
        list.remove(1);
        System.out.println(list);
    }
}
