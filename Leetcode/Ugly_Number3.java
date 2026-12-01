package Leetcode;

public class Ugly_Number3 {

    public static int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = Long.MAX_VALUE;
        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = mid / a + mid / b + mid / c - mid / lcm(a, b) - mid / lcm(b, c) - mid / lcm(a, c) + mid / lcm(a, lcm(b, c));
            if (count >= n) {
                high = mid; 
            }else {
                low = mid + 1;
            }
        }
        return (int) low;
    }

    public static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    public static void main(String[] args) {
        System.out.println(nthUglyNumber(1000000000, 2, 217983653, 336916467));
    }
}
