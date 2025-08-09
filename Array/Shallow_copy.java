import java.util.Scanner;
public class Shallow_copy {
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
        int arr_2[]=arr;
        System.out.println("Copied array:");
        print(arr_2);
        arr_2[0]=0;
        arr_2[1]=0;
        arr_2[2]=0;
        System.out.println("Original array after correction:");
        print(arr);
        System.out.println("copied arrya after correction:");
        print(arr_2);

       
    } 
    public static void print(int arr[]){
        for (int i = 0; i <arr.length; i++) {
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }
}
