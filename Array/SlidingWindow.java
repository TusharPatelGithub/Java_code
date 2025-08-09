import java.util.ArrayList;

public class SlidingWindow {
    public static void printingsubArray(int arr[],int n,int k){
        int s=0;
        int e=0;
        
        ArrayList <Integer> l1=new ArrayList<>();
        while(e<n){
            int curr=e-s+1;
            l1.add(arr[e]);
        if(curr<k){
            e++;

        }
        else if(curr==k){
            l1.remove(0);
            s++;
            e++;
        }
    }
    }
    public static void main(String[] args) {
        int arr[]={10,20,40,50,70,80};
        int n=arr.length;
        int k=4;
        printingsubArray(arr,n,k);
        
    }
    
}
