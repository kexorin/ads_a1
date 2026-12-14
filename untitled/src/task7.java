import java.util.Scanner;

public class task7 {
    static long calls = 0; // rec func counter

    // change places 2 symb in arr chars
    static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    //with rec moving places starting in idx
    static void permute(char[] arr, int idx) {
        calls++; //count rec func

        //basecase at endline posting changings
        if (idx == arr.length - 1) {
            System.out.println(new String(arr));
            return;
        }

        // rec V call places idx symb through rec step
        permuteStep(arr, idx, idx);
    }

    // helping rec func instead of cycle on choosing elem for IDX position
    static void permuteStep(char[] arr, int idx, int i) {
        calls++; // rec call to count

        if (i == arr.length) {
            return; // took all variants to place idx
        }

        swap(arr, idx, i);      //  arr[i] replaces idx
        permute(arr, idx + 1);  // rec ending
        swap(arr, idx, i);      // return array back

        permuteStep(arr, idx, i + 1); // next i + 1
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNext()) {
            System.out.println("Empty input");
            return;
        }
        String s = sc.next(); // reading

        calls = 0;
        permute(s.toCharArray(), 0);
        System.out.println("calls: " + calls);
    }
}