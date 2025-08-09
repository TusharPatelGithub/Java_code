import java.util.Scanner;

public class Insertion {
    public static void print(int arr[]){
for (int i = 0; i < arr.length; i++) {
    System.out.print(arr[i]+" ");
}
       
    }

    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter the n size: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j >= 1; j--) {
                if(arr[j]<arr[j-1]){
                    int temp=arr[j-1];
                    arr[j-1]=arr[j];
                    arr[j]=temp;
                    
                }else break;
            }
        }print(arr);
    }
    
}
