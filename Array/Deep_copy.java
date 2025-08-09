import java.util.Arrays;
import java.util.Scanner;
public class Deep_copy {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
       arr[0]=10;
       arr[1]=20;
       arr[2]=30;
       arr[3]=40;
       arr[4]=50;

        System.out.println("Original Array:");
        print(arr);
        // int arr_2[]=arr.clone();
        // Or
        // int arr_2[]=Arrays.copyOf(arr,3);
        // or
        int arr_2[]=Arrays.copyOfRange(arr, 1, 3);
        System.out.println("Copied array:");
        print(arr_2);

       
    } 
    public static void print(int arr[]){
        for (int i = 0; i <arr.length; i++) {
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }
}
