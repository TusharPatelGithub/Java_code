import java.util.Scanner;
public class P1 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            if(arr[i]%2==0){
            System.out.println("prime number is: "+arr[i]);
        }else{
            System.out.println("Odd number is: "+arr[i]);
        }
    }
    }
        
}