
import java.util.*;

public class Grandma_Capa_knits_Scarf1582C {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int left = 0;
            int right = n - 1;
            boolean flag = false;
            while (left <= right) {
                char l = s.charAt(left);
                char r = s.charAt(right);
                if (l == r) {
                    left++;
                    right--;
                } else {
                    flag = true;
                    int first = helper(s, left, right, s.charAt(left));
                    int second = helper(s, left, right, s.charAt(right));
                    if (first == -1 && second == -1) {
                        System.out.println(-1);
                        break;
                    }
                    if (first == -1) {
                        System.out.println(second);
                        break;
                    }
                    if (second == -1) {
                        System.out.println(first);
                        break;
                    } else {
                        System.out.println(Math.min(first, second));
                        break;
                    }
                }
            }
            if (!flag) {
                System.out.println(0);
            }
        }
    }

    public static int helper(String s, int left, int right, char x) {
        int count = 0;
        while (left <= right) {
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else if (s.charAt(left) == x) {
                count++;
                left++;
            } else if (s.charAt(right) == x) {
                right--;
                count++;
            } else {
                return -1;
            }
        }
        return count;
    }
}
