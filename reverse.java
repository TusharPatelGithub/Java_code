import java.util.*;
public class reverse {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        System.out.print("Enter the array element:"); 
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Reversed array is: \n");
        for(int i=arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
    }
}

    
}
