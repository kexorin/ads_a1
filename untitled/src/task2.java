import java.util.Scanner;

public class task2 {
    static int calls = 0;

    // search MAX for the first n in massive
    static int findMax(int[] arr, int n) {
        calls++;

        // base case- one left
        if (n == 1) {
            return arr[0];
        }

        // rec step max first comparing with massive
        int prevMax = findMax(arr, n - 1);
        if (arr[n - 1] > prevMax) {
            return arr[n - 1];
        }
        return prevMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            System.out.println("No input");
            return;
        }

        int n = sc.nextInt(); // siiize
        if (n <= 0) {
            System.out.println("Array size must be > 0");
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) { // reading
            arr[i] = sc.nextInt();
        }

        calls = 0;
        int maxVal = findMax(arr, n);

        System.out.println(maxVal);
        System.out.println("calls: " + calls);
    }
}