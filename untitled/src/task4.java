import java.util.Scanner;

public class task4 {
    static long calls = 0; // count for func G

    // G(n) for G(0) = p, G(1) = q, G(n) = G(n-1) + G(n-2)
    static long G(int n, long p, long q) {
        calls++; // in call so count ++

        if (n == 0) return p; // basecase1 n == 0 retutns p
        if (n == 1) return q; // base case 2 n == 1 returns q

        // rec step: sum of 2 without results
        return G(n - 1, p, q) + G(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // read p q n
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        // for n<0 stopppp
        if (n < 0) {
            System.out.println("n must be >= 0");
            return;
        }

        calls = 0; //reset counter
        long ans = G(n, p, q);

        System.out.println(ans + " (calls: " + calls + ")");
    }
}