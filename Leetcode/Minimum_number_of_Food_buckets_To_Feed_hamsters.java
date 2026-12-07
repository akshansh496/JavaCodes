package Leetcode;

public class Minimum_number_of_Food_buckets_To_Feed_hamsters {

    public static int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        StringBuilder str = new StringBuilder(hamsters);
        int count = 0;
        for (int i = 0; i < n; i++) {
            char x = str.charAt(i);
            if (x == 'H') {
                if (i - 1 >= 0 && str.charAt(i - 1) == 'F') {
                    continue;
                }
                if (i + 1 < n && str.charAt(i + 1) == '.') {
                    count++;
                    str.setCharAt(i + 1, 'F');
                } else {
                    if (i - 1 < 0 || str.charAt(i - 1) == 'H') {
                        return -1; 
                    }else {
                        str.setCharAt(i - 1, 'F');
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(minimumBuckets("H..H"));
    }
}
