
import java.util.*;

public class Stone_Age_Problem_1679B {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();

        long arr[] = new long[n];
        long sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
            sum += arr[i];
        }

        HashSet<Integer> set = new HashSet<>();
        boolean general = false;
        long generalValue = 0;

        List<List<Long>> queries = new ArrayList<>();

        for (int i = 0; i < q; i++) {
            List<Long> temp = new ArrayList<>();

            temp.add(sc.nextLong());

            if (temp.get(0) == 1) {
                temp.add(sc.nextLong());
                temp.add(sc.nextLong());
            } else {
                temp.add(sc.nextLong());
            }

            queries.add(new ArrayList<>(temp));
        }

        for (int i = 0; i < q; i++) {

            int t = queries.get(i).get(0).intValue();

            if (t == 1) {

                int x = queries.get(i).get(1).intValue();
                long y = queries.get(i).get(2);

                if (general && !set.contains(x)) {
                    sum = sum - generalValue + y;
                } else {
                    sum = sum - arr[x - 1] + y;
                }

                arr[x - 1] = y;
                set.add(x);

                System.out.println(sum);

            } else {

                general = true;

                long y = queries.get(i).get(1);
                generalValue = y;

                sum = n * y;

                System.out.println(sum);

                set = new HashSet<>();
            }
        }
    }
}
