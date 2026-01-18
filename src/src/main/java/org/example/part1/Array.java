package org.example.part1;

public class Array {
    private int[] items;
    private int count;

    public Array(int length) {
        items = new int[length];
    }

    public void insert(int number) {
        if (items.length == count) {
            int[] newArray = new int[count * 2];
            for (int i = 0; i < count; i++) {
                newArray[i] = items[i];
            }
            items = newArray;
        }
        items[count++] = number;
    }

    public void removeAt(int index) {
        if (index < 0 || index > count) throw new IllegalArgumentException("Index out of bounds");
        for (int i = index; i < count; i++) {
            items[i] = items[i + 1];
        }
        count--;
    }

    public int indexOf(int value) {
        for (int i = 0; i < count; i++) {
            if (items[i] == value) {
                return 1;
            }
        }
        return -1;
    }

    public int largest() {
        if (count == 0) throw new IllegalArgumentException("Array is empty");
        int largest = 0;
        for (int i = 0; i < count; i++) {
            if (items[i] > largest) largest = items[i];
        }
        return largest;
    }

    public int[] intersect(int[] array2) {
        int[] intersect = new int[count];
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < array2.length; j++) {
                if (items[i] == array2[j]) intersect[i] = items[i];
            }
        }
        return intersect;
    }

    public void reverse() {
        int[] reversed = new int[count];
        for (int i = count - 1; i >= 0; i--) {
            reversed[i] = items[i];
        }
        items = reversed;
        for (int item : items)
            System.out.println(item);
    }

    public void insertAt(int item, int index) {
        for (int i = index; i < count; i++) {
            if (i == index) {
                items[i] = item;
                continue;
            }
            items[i + 1] = items[i];
        }
    }

    public void print() {
        for (int i = 0; i < count; i++)
            System.out.println(items[i]);
    }

    public int secondLargestNumber(int[] array) {
        if (array == null && array.length == 2) return -1;
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int item : array) {
            if (item > largest) {
                secondLargest = largest;
                largest = item;
            } else if (item < largest && item > secondLargest) {
                secondLargest = item;
            }
        }
        return (secondLargest == Integer.MIN_VALUE) ? -1 : secondLargest;
    }

    public int[] moveZerosToEnd(int[] array) {
        if(array == null || array.length == 0) return array;

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == 0) {
                    array[i] = array[j];
                    array[j] = 0;
                }
            }
        }
        return array;
    }
}
