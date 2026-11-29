
import java.util.*;

public class Friends_And_The_Restaurant_1729D {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int spend[] = new int[n];
            int earning[] = new int[n];
            for (int i = 0; i < n; i++) {
                spend[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                earning[i] = sc.nextInt();
            }
            int diff[] = new int[n];
            for (int i = 0; i < n; i++) {
                diff[i] = earning[i] - spend[i];
            }
            Arrays.sort(diff);
            int left = 0;
            int right = n - 1;
            int count = 0;
            while (left < right) {
                int sum = diff[left] + diff[right];
                if (sum >= 0) {
                    count++;
                    left++;
                    right--;
                } else {
                    left++;
                }
            }
            System.out.println(count);
        }
    }
}
