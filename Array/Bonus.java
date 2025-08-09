// return the smallest and the largest element of a array in a new function array

import java.util.Scanner;

public class Bonus {
    static int Largest_Smallest(int arr[]){
        int least=arr[0];
        int max =arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(least<=arr[i]){
                least=arr[0];
            }else{
                least=arr[i];
            }
        }return least;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println(Largest_Smallest(arr));
    }
}
