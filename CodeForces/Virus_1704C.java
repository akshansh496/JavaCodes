
import java.util.*;

public class Virus_1704C {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int arr[] = new int[m];
            for (int i = 0; i < m; i++) {
                arr[i] = sc.nextInt();
            }
            if (n == m) {
                System.out.println(n);
                continue;
            }
            Arrays.sort(arr);
            int diff[] = new int[m];
            for (int i = 0; i < m - 1; i++) {
                diff[i] = arr[i + 1] - arr[i] - 1;
            }
            diff[m - 1] = n - arr[m - 1] + arr[0] - 1;
            Arrays.sort(diff);
            long saved = 0, days = 0;
            for (int i = m - 1; i >= 0; i--) {
                long rem = diff[i] - 2 * days;
                if (rem <= 0) {
                    break;
                }
                if (rem == 1) {
                    saved += 1;
                    days += 1;
                } else {
                    saved += rem - 1;
                    days += 2;
                }
            }
            System.out.println(n - saved);
        }
    }
}
