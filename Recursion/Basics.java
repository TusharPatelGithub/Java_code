import java.util.Scanner;

public class Basics{
    static int pow(int a,int b){
        if(b==0){
            // System.out.println(sum);
            return 1;
        }int x=pow(a, b/2);
        int mul=0;
        if(b%2!=0){
            mul= a*x*x;
        }else if(b%2==0){
            mul=x*x;
        }return mul;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=5;
        System.out.println( pow(a,b));
    }
}