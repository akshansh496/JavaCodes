package Leetcode;

public class First_Matching_Characters_From_Both_Ends {

    public static int firstMatchingIndex(String s) {
        int i = 0;
        while (i <= s.length() - 1 - i) {
            if (s.charAt(i) == s.charAt(s.length() - 1 - i)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(firstMatchingIndex("abcacbd"));
    }
}
