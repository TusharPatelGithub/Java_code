import java.util.Scanner;

public class A38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array element: ");
        int n = sc.nextInt(); 
        int[] d = new int[n - 1]; 
        for (int i = 0; i < n - 1; i++) {
            d[i] = sc.nextInt();
        }

        int a = sc.nextInt(); 
        int b = sc.nextInt(); 

        // Calculate the total time required to advance from rank a to rank b
        int total_time = 0;
        for (int i = a - 1; i < b - 1; i++) {
            total_time =total_time + d[i];
        }

        System.out.println(total_time);
    }
}

