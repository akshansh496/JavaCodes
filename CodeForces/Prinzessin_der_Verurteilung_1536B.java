
import java.util.*;

public class Prinzessin_der_Verurteilung_1536B {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            boolean flag = false;
            for (char x = 'a'; x <= 'z'; x++) {
                if (!s.contains("" + x)) {
                    System.out.println(x);
                    flag = true;
                    break;
                }
            }
            if (flag) {
                continue;
            }
            for (char x = 'a'; x <= 'z'; x++) {
                for (char y = 'a'; y <= 'z'; y++) {
                    if (!s.contains("" + x + y)) {
                        System.out.println("" + x + y);
                        flag = true;
                        break;
                    }
                }
                if (flag) {
                    break;
                }
            }
            if (flag) {
                continue;
            }
            for (char x = 'a'; x <= 'z'; x++) {
                for (char y = 'a'; y <= 'z'; y++) {
                    for (char z = 'a'; z <= 'z'; z++) {
                        if (!s.contains("" + x + y + z)) {
                            System.out.println("" + x + y + z);
                            flag = true;
                            break;
                        }
                    }
                    if (flag) {
                        break;
                    }
                }
                if (flag) {
                    break;
                }
            }
        }
    }
}
