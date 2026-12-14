import java.util.Scanner;

public class task3 {
    // separated counters of functions` calls
    static long slowCalls = 0;
    static long fastCalls = 0;

    // M ostatok 0, m - 1
    static long modNorm(long val, long m) {
        long res = val % m;
        if (res < 0) {
            res += m;
        }
        return res;
    }

    // 1) rec a^n = a * a^(n-1) on M
    static long powSlow(long a, long n, long m) {
        slowCalls++; // in func

        // base case 0 in 1 m == 1
        if (n == 0) {
            return modNorm(1, m);
        }

        // rec step n- 1 multiplying by A in module M
        long base = modNorm(a, m);
        long half = powSlow(base, n - 1, m);
        return modNorm(base * half, m);
    }

    // 2) raise in a power by div n/2
    static long powFast(long a, long n, long m) {
        fastCalls++; // in func

        // basecase n == 0
        if (n == 0) {
            return modNorm(1, m);
        }

        long base = modNorm(a, m);

        // n even so (a (n/2)) ^2 mod m
        if (n % 2 == 0) {
            long half = powFast(base, n / 2, m);
            return modNorm(half * half, m);
        }

        // n is odd
        long half = powFast(base, (n - 1) / 2, m);
        long squared = modNorm(half * half, m);
        return modNorm(base * squared, m);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextLong()) {
            System.out.println("No input");
            return;
        }
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        // check boards for module and -
        if (m <= 0) {
            System.out.println("Modulus m must be > 0");
            return;
        }
        if (n < 0) {
            System.out.println("Negative exponent is not supported in basic integer power here");
            return;
        }

        // func1
        slowCalls = 0;
        long ansSlow = powSlow(a, n, m);

        // func2
        fastCalls = 0;
        long ansFast = powFast(a, n, m);

        System.out.println("Slow result: " + ansSlow + " | calls: " + slowCalls);
        System.out.println("Fast result: " + ansFast + " | calls: " + fastCalls);
    }
}