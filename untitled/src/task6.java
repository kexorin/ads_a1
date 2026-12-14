import java.util.Scanner;

public class task6 {
    static long calls = 0; // rec func count of calls
    static long moves = 0; // move count

    // from>>to using aux as free space
    static void hanoi(int n, char from, char aux, char to) {
        calls++; // in rec func

        if (n <= 0) {
            return; // base case when nothing to move
        }

        // n-1 up to aux
        hanoi(n - 1, from, to, aux);

        // moving last n on  to
        moves++;
        System.out.println("disk " + n + ": " + from + "->" + to);

        //  n-1 from aux on to
        hanoi(n - 1, aux, from, to);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // read all n

        calls = 0;
        moves = 0;
        hanoi(n, 'A', 'B', 'C');

        System.out.println(moves);
        System.out.println("calls: " + calls);
    }
}