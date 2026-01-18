package org.example.part1;

import java.util.LinkedList;

public class HashTable {
    private class Entry {
        private int key;
        private String value;

        public Entry(int key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry>[] entries = new LinkedList[5];

    public void put(int key, String value) {
        var index = hash(key);
        if (entries[index] == null) {
            entries[index] = new LinkedList<>();
        }
        var bucket = entries[index];
        for (var entry : bucket) {
            if (entry.key == key) {
                entry.value = value;
                return;
            }
        }
        bucket.add(new Entry(key, value));
    }

    public String get(int key) {
        Entry entry = getEntry(key);
        if(entry == null)
            throw new IllegalStateException();
        return entry.value;
    }

    public void remove(int key) {
        Entry entry = getEntry(key);
        if(entry == null)
            throw new IllegalStateException();
        entries[hash(key)].remove(entry);
    }

    private Entry getEntry(int key) {
        var index = hash(key);
        var bucket = entries[index];
        if(bucket == null)
            throw new IllegalStateException();
        for (var entry : bucket) {
            if(entry.key == key)
                return entry;
        }
        return null;
    }

    private LinkedList<Entry> getBucket(int key) {
        var index= hash(key);
        var bucket = entries[index];
        if(bucket == null)
            throw new IllegalStateException();

        return bucket;
    }

    private int hash(int key) {
        return key % entries.length;
    }
}
