import java.util.Scanner;
import java.util.Arrays;

public class Rotation_Array {
    static int[] rotation(int arr[], int k) {
        int n = arr.length;

        // Ensure k is within bounds of the array size
        k = k % n;

        // Temporary array to store rotated elements
        int[] ans = new int[n];
        int j = 0;

        // Copy last k elements to the start of the new array
        for (int i = n - k; i < n; i++) {
            ans[j++] = arr[i];
        }

        // Copy the remaining elements to the new array
        for (int i = 0; i < n - k; i++) {
            ans[j++] = arr[i];
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input the array size
        System.out.println("Enter the array size: ");
        int a = sc.nextInt();

        // Initialize the array
        int[] arr = new int[a];

        // Input the array elements
        System.out.println("Enter the array elements: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Input the number of rotations
        System.out.println("Enter the number of rotations (k): ");
        int k = sc.nextInt();

        // Perform rotation and store the result
        int[] rotatedArray = rotation(arr, k);

        // Print the rotated array
        System.out.println("Rotated Array: " + Arrays.toString(rotatedArray));

        sc.close(); // Close the scanner
    }
}
