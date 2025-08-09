import java.util.Scanner;
public class binarySearch {
    public static boolean binary(int arr[],int n,int target){
        int s=0;int e=n-1;
        while(s<=e){
            int mid=(s+e)/2;
            if(arr[mid]==target) return true;
            else if(arr[mid]>target) e=mid-1;
            else s=mid+1;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={56,58,59,60,78,80};
        int n=arr.length;
        int target=sc.nextInt();
        boolean ans=binary(arr, n, target);
        System.out.println(ans);
    }
    
}
