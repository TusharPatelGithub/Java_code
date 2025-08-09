import java.util.Scanner;
import java.util.Arrays;

public class Reverse_Array {
    static int[] swap(int[] a) {
        int n = a.length;
        for (int i = 0; i < n / 2; i++) {
            // Swap the elements
            int temp = a[i];
            a[i] = a[n - i - 1];
            a[n - i - 1] = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[6];
        System.out.println("Enter 6 elements:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        a = swap(a);
        System.out.println("Reversed Array: " + Arrays.toString(a));
    }
}
