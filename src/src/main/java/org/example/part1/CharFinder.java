package org.example.part1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class CharFinder {
    public int[] items;
    public int count = 0;

    public CharFinder(int capacity) {
        items = new int[capacity];
    }

    public char findNonFirstRepeatingChar(String str) {
        HashMap<Character, Integer> map = new HashMap<>();
        var chars = str.toCharArray();
        for (char ch : chars) {
            var count = map.containsKey(ch) ? map.get(ch) : 0;
            map.put(ch, count + 1);
        }

        for (var ch : chars) {
            if (map.get(ch) == 1) return ch;
        }

        return Character.MIN_VALUE;
    }

    public char findFirstRepeatingChar(String str) {
        Set<Character> set = new HashSet<>();
        for(char ch : str.toCharArray()){
            if(set.contains(ch)) return ch;
            set.add(ch);
        }
        return Character.MIN_VALUE;
    }

    public String firstNonRepeatedChar(String str) {
        int v = 0;
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    v++;
                }
            }
            if (v == 1) {
                return str.charAt(i) + "";
            } else {
                v = 0;
            }
        }
        return "";
    }
}
