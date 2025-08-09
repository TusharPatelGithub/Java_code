import java.util.*;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the searching element:");
        int x=sc.nextInt();
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean flag=false;
        for(int i=0;i<n;i++){
            if(arr[i]==x){
                flag=true;
                break;
        }
    }if(flag==true){
        System.out.println("Found:");
    }else{
        System.out.println("not found");
    }

    }
    
}
