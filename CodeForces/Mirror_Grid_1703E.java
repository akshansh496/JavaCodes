
import java.util.*;

public class Mirror_Grid_1703E {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int grid[][] = new int[n][n];
            for (int i = 0; i < n; i++) {
                String s = sc.next();
                for (int j = 0; j < n; j++) {
                    grid[i][j] = s.charAt(j) - '0';
                }
            }
            int ans = 0;
            for (int idx = 0; idx < n / 2; idx++) {
                {
                    for (int i = idx; i < n - 1 - idx; i++) {
                        int ones = 0;
                        int zeros = 0;
                        int r1 = idx, c1 = i;
                        int r2 = c1, c2 = n - 1 - r1;
                        int r3 = c2, c3 = n - 1 - r2;
                        int r4 = c3, c4 = n - 1 - r3;
                        if (grid[r1][c1] == 0) {
                            zeros++;
                        } else {
                            ones++;
                        }
                        if (grid[r2][c2] == 0) {
                            zeros++;
                        } else {
                            ones++;
                        }
                        if (grid[r3][c3] == 0) {
                            zeros++;
                        } else {
                            ones++;
                        }
                        if (grid[r4][c4] == 0) {
                            zeros++;
                        } else {
                            ones++;
                        }
                        ans += Math.min(zeros, ones);
                    }
                }
            }
            System.out.println(ans);
        }
    }
}
