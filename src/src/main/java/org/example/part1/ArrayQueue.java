package org.example.part1;

import java.util.Arrays;

public class ArrayQueue {
    int[] array;
    int front = 0;
    int rear = 0;
    int count = 0;

    public ArrayQueue(int capacity) {
        array = new int[capacity];
    }

    public void enqueue(int value) {
        if (count == array.length) {
            throw new IllegalStateException();
        }
        array[rear] = value;
        rear = (rear + 1) % array.length;
        count++;
    }

    public int dequeue() {
        if (count == 0) {
            throw new IllegalStateException();
        }
        var item = array[front];
        array[front] = 0;
        front = (front + 1) % array.length;
        count--;
        return item;
    }

    public void peek() {
        if (count == 0) System.out.println("Queue is empty");
        else System.out.println(array[front]);
    }

    public void isEmpty() {
        if (count == 0) System.out.println("Queue is empty");
    }

    public void isFull() {
        if (count == array.length) System.out.println("Queue is full");
    }


    @Override
    public String toString() {
        return Arrays.toString(array);
    }

}
