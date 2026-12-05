package Leetcode;

import java.util.Stack;

public class Resulting_String_After_Adjacent_removal {

    public static String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char x = s.charAt(i);
            if (st.isEmpty()) {
                st.push(x); 
            }else {
                int temp = Math.abs(x - st.peek());
                if (temp == 1 || temp == 25) {
                    st.pop(); 
                }else {
                    st.push(x);
                }
            }
        }
        StringBuilder str = new StringBuilder();
        while (!st.isEmpty()) {
            str.append(st.pop());
        }
        return str.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(resultingString("zadb"));
    }
}
