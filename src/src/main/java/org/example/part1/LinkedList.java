package org.example.part1;

import java.util.NoSuchElementException;

public class LinkedList {
    private class Node {
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node first;
    private Node last;
    private int size;

    public void addFirst(int value) {
        Node newNode = new Node(value);

        if(isEmpty()){
            first = last = newNode;
        }
        else{
            newNode.next = first;
            first = newNode;
        }
        size++;
    }

    public void addLast(int value){
        Node newNode = new Node(value);

        if(isEmpty()){
            first = last = newNode;
        }else{
            last.next = newNode;
            last = last.next;
        }

        size++;
    }

    public void deleteFirst(){
        if(isEmpty()) throw new NoSuchElementException();
        if(first == last) {first = last = null;}
        else
            first = first.next;
        size--;
    }

    public void deleteLast(){
        Node temp = first;

        if(isEmpty()) throw new NoSuchElementException();
        if(first == last) {first = last = null; return;}

        while(temp != null){
            if(temp.next == last){
                temp.next = null;
                last = temp;
            }
            temp = temp.next;
        }

        size--;
    }

    public boolean contains(int value) {
        Node temp = first;
        while (temp != null) {
            if (temp.value == value) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public int indexOf(int value) {
        int count = 0;
        Node temp = first;
        while (temp != null) {
            if (temp.value == value) {
                return count;
            }
            count = count + 1;
            temp = temp.next;
        }
        return -1;
    }

    public void print() {
        Node temp = first;
        System.out.print("[");
        while (temp != null) {
            System.out.print(temp.value + ",");
            temp = temp.next;
        }
        System.out.print("]");
    }

    private boolean isEmpty() {
        return first == null;
    }

    public int size() {
        return size;
    }

    public int[] toArray() {
        int[] array = new int[size];
        var current = first;
        for (int index = 0; index < size; index++) {
            array[index] = current.value;
            current = current.next;
        }
        return array;
    }

    public void reverse() {
        if (isEmpty()) return;
        Node current = first;
        Node prev = null;
        while (current != null){
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        last = first;
        last.next = null;
        first = prev;
    }

    public int getKthFromEnd(int k){
        if(k <= 0 || k > size || first == null) throw new NoSuchElementException();

        Node firstPointer = first;
        Node secondPointer = first;
        for (int i = 0; i < k - 1; i++){
            secondPointer = secondPointer.next;
        }
        while (secondPointer.next != null){
            firstPointer = firstPointer.next;
            secondPointer = secondPointer.next;
        }

        return firstPointer.value;
    }

    public void printMiddle(){
        var a = first;
        var b = first;
        while (b != last && b.next != last) {
            b = b.next.next;
            a = a.next;
            }

        if (b == last)
             System.out.println(a.value);
        else
         System.out.println(a.value + "," + a.next.value);
    }
}
