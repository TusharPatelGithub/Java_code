import java.util.Arrays;

public class BuiltInMethod {
    public static void main(String[] args) {
        int arr[]={-23,20,-30,10,-50};
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        // for sorting in ascending order
    //  Arrays.sort(arr);
      System.out.println();
    //   for(int i=0;i<arr.length;i++){
    //     System.out.print(arr[i]+ " ");
    //   }
      // COPY 
      int brr[]=Arrays.copyOf(arr,arr.length);
      brr[0]=100;
      for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
    }
    System.out.println();
    for(int i=0;i<brr.length;i++){
        System.out.print(brr[i]+ " " );
    }
    
}
    
}
