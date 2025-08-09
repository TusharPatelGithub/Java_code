import java.util.Scanner;
public class prime_array {
    public static void array(int arr[]) {
        int count=0;
        for(int i=0;i<arr.length;i++){
        for(int j=1;j<=arr[i];j++){
            if(arr[i]%j==0){
                count++;
            }
        }
        if(count==2){
            System.out.println(arr[i]);

        }else{
            System.out.println("prime number not found:");
        }
    }
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        array(arr);
        
        
    }
    
}
