public class BinarySearch {
    public static void main(String[] args) {
        int target =100;
        int arr[]={10,20,30,50,60,70,80,90,100};
        int n=arr.length;
        int s=0;
        int e=n-1;
        
        while(s<=e){
        int mid=(s+e)/2;
        if(target==arr[mid]){
            System.out.println(mid+1);
            break;
        }else if(target<arr[mid]){
            e=mid-1;
        }else if(target>arr[mid]){
            s=mid+1;
        }
        }
        
    }
    
}
