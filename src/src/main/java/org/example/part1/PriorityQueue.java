package org.example.part1;

import java.util.Arrays;

public class PriorityQueue {
    int[] items;
    public int count = 0;

    public PriorityQueue(int capacity) {
        items = new int[capacity];
    }

    public void enqueue(int value) {
        if (count == items.length) throw new IllegalStateException();

        int i;
        for (i = count - 1; i >= 0; i--) {
            if (items[i] > value) {
                items[i + 1] = items[i];
            } else {
                break;
            }
        }
        items[i + 1] = value;
        count++;
    }

    @Override
    public String toString() {
        return Arrays.toString(items);
    }
}
