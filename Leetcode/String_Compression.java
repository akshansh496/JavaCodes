package Leetcode;

import java.util.*;

public class String_Compression {

    public static int compress(char[] chars) {
        int n = chars.length;
        int idx = 0;
        int i = 0;
        while (i < n) {
            char curr = chars[i];
            int count = 0;
            while (i < n && chars[i] == curr) {
                i++;
                count++;
            }
            chars[idx++] = curr;
            if (count > 1) {
                for (char c : Integer.toString(count).toCharArray()) {
                    chars[idx++] = c;
                }
            }
        }
        System.out.println(Arrays.toString(chars));
        return idx;
    }

    public static void main(String[] args) {
        char chars[] = {'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'c', 'c', 'c', 'c', 'c', 'c', 'c', 'c', 'c', 'c', 'c', 'c', 'c', 'c',};
        System.out.println(compress(chars));
    }
}
