
import java.util.*;

public class Make_Them_Equal_1594C {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            char target = sc.next().charAt(0);
            String s = sc.next();
            HashSet<Integer> set = new HashSet<>();
            HashSet<Integer> ans = new HashSet<>();
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) != target) {
                    set.add(i + 1);
                }
            }
            for (int i = 2; i <= n; i++) {
                Iterator<Integer> it = set.iterator();
                while (it.hasNext()) {
                    int key = it.next();
                    if (key % i != 0) {
                        if (!ans.contains(i)) {
                            ans.add(i);
                        }
                        set.remove(key);
                    }
                }
            }
            System.out.println(ans.size());
            for (Integer key : ans) {
                System.out.print(key + " ");
            }
        }
    }
}
