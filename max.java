import java.util.*;
public class max {
    public static void search(int arr []){
        int max=arr[0];
        for(int i=0;i<arr.length-1;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println(max);
        


        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length-1;i++){
            arr[i]=sc.nextInt();
        }
        search(arr);
    }
    
}
