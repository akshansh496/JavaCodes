
import java.util.*;

public class Binary_Deque_1692E {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int s = sc.nextInt();
            int arr[] = new int[n];
            TreeMap<Integer, Integer> map = new TreeMap<>();
            map.put(0, -1);
            int max = 0;
            int prev = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = prev + sc.nextInt();
                if (arr[i] >= s) {
                    max = Math.max(max, i - map.get(arr[i] - s));
                }
                prev = arr[i];
                map.putIfAbsent(arr[i], i);
            }
            if (max == 0) {
                System.out.println(-1);
                continue;
            }
            System.out.println(n - max);
        }
    }
}
