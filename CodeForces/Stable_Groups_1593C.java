
// import java.util.*;
// public class Stable_Groups_1593C {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         long k = sc.nextLong();
//         long x = sc.nextLong();
//         long arr[] = new long[n];
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextLong();
//         }
//         Arrays.sort(arr);
//         int idx = 0;
//         List<Long> list = new ArrayList<>();
//         while (idx < n - 1) {
//             long diff = arr[idx + 1] - arr[idx];
//             if (diff > x) {
//                 list.add((diff - 1) / x);
//             }
//             idx++;
//         }
//         Collections.sort(list);
//         Iterator<Long> iterator = list.iterator();
//         while (iterator.hasNext()) {
//             long item = iterator.next();
//             if (item <= k) {
//                 k -= item;
//                 iterator.remove();
//             }
//         }
//         System.out.println(list.size() + 1);
//     }
// }
import java.io.*;
import java.util.*;

public class Stable_Groups_1593C {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());
        long x = Long.parseLong(st.nextToken());

        long[] arr = new long[n];
        int filled = 0;
        while (filled < n) {
            if (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    break;
                }
                st = new StringTokenizer(line);
                continue;
            }
            arr[filled++] = Long.parseLong(st.nextToken());
        }

        Arrays.sort(arr);

        long[] costs = new long[Math.max(0, n - 1)];
        int costCount = 0;
        for (int i = 0; i < n - 1; i++) {
            long diff = arr[i + 1] - arr[i];
            if (diff > x) {
                costs[costCount++] = (diff - 1) / x;
            }
        }

        Arrays.sort(costs, 0, costCount);

        long groups = costCount + 1L;
        for (int i = 0; i < costCount; i++) {
            if (costs[i] <= k) {
                k -= costs[i];
                groups--;
            } else {
                break;
            }
        }

        System.out.println(groups);
    }
}
