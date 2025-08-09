public class Selection {
    public static void main(String[] args) {
        int arr[]={5,4,3,2,1};
        print(arr);
        System.out.println();
        for(int i=0;i<arr.length-1;i++){
            int min=Integer.MAX_VALUE;
            int min_idx=-1;
            for(int j=i;j<arr.length;j++){
            if(arr[j]<min){
                min=arr[j];
                min_idx=j;
            }
        }
        int temp=arr[i];
        arr[i]=arr[min_idx];
        arr[min_idx]=temp;
    }
    print(arr);
}
public static void print(int arr[]) {
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
    
}
}
