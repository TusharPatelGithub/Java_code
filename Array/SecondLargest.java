import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int m=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
            
        }for (int i = 0; i < arr.length; i++) {
            m=Math.max(m,arr[i]);
            
        }int sm=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!=m){
                sm=Math.max(sm,arr[i]);
            }
        }
        System.out.println(m);
        System.out.println(sm);

    }
    
}
