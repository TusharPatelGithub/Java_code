//Searching 
import java.util.*;
 public class search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of element:");
        int n=sc.nextInt();
        System.out.println("Enter the number:");
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the searched number:");
        int ele=sc.nextInt();
        s1(arr, ele);


    }
    public static void s1(int arr[], int ele){
        int pos=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==ele){
                pos=i;
                break;
            }
        }
        if(pos>-1){
            System.out.println(pos);
        }else{
            System.out.println("Not found:");
        }
    }

}
// import java.util.*;
// public class search {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int arr[]=new int[5];
//         for(int i=0;i<arr.length;i++){
//             arr[i]=sc.nextInt();
//         }
//         int ele=sc.nextInt();
//         search1(arr, ele);

//     }
//     public static void search1(int[] arr,int ele){

//         int pos=-1;
//         for(int i=0;i<arr.length;i++){
//             if(arr[i]==ele){
//                 pos=i;
//                 break;
//             }
//         }
//         if(pos>-1){
//             System.out.println("found at position "+pos);
//         }else{
//             System.out.println("not found");
//         }

//     }
    
// }
