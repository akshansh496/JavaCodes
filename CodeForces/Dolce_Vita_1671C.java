
import java.util.*;

public class Dolce_Vita_1671C {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();

            long arr[] = new long[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLong();
            }

            Arrays.sort(arr);

            long prefixSum[] = new long[n];
            prefixSum[0] = arr[0];

            for (int i = 1; i < n; i++) {
                prefixSum[i] = prefixSum[i - 1] + arr[i];
            }

            long count = 0;

            for (int i = n - 1; i >= 0; i--) {

                long temp = x - prefixSum[i];

                if (temp < 0) {
                    continue;
                }

                count += temp / (i + 1) + 1;
            }

            System.out.println(count);
        }
    }
}
