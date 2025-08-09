import java.util.Scanner;
public class Fibo_Recursion {
    public static void rec(int a,int b,int n){
        if(n==0){
            return;
        }
        int c=a+b;
        System.out.println(c);
        rec(b, c, n-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=0;
        System.out.println(a);
        int b=1;
        System.out.println(b);
        rec(a, b, n);
    }     
}  
