// Fibonacci
import java.util.*;
public class fibonacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=0;
        // System.out.println(a);
        int b=1;
        System.out.println(b);
        int sum=0;
        for(int i=0;i<n;i++){
            sum=a+b;
            a=b;
            b=sum;
            System.out.println(sum);
        }
    }
    
}
