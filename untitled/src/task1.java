import java.util.Scanner;

public class task1 {
    static int calls = 0;

    static int sumDigits(int n, int b) {
        calls++;
        if (n < 0) {
            return sumDigits(-n, b); //s otricatelnym
        }
        if (n == 0) {
            return 0;
        }
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();

        if (b < 2) {
            System.out.println("Base must be >= 2");
            return;
        }

        calls = 0;
        int ans = sumDigits(n, b);

        System.out.println(ans);
        System.out.println("calls: " + calls);
    }
}