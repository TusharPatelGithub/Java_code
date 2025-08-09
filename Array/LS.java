import java.util.Scanner;
public class LS {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of variables:");
        int a=sc.nextInt();
        System.out.println("Enter the Searching element:");
        int x=sc.nextInt();
        int arr[]=new int[a];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
       Linear_S(arr, x);

    }
    public static void print(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
    }
    public static void Linear_S(int arr[],int x){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                System.out.println("Found: ");
                System.out.println("Element is found at "+i+1+" index:");
                break;
            }
            else 
            {
                System.out.println("Not found: ");
            }

    }
    
}
}
