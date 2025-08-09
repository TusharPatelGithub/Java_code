import java.util.Scanner;

public class sumOfN {
    public static int print(int n){
        if(n==0){
            // System.out.println(sum);
            return 0;
        }else{
            return n+print(n-1);
        }   

    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println( print(n));
        
    }
    
}
