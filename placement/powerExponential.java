import java.util.Scanner;

public class powerExponential {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=3;
        int b=6;
        while(b>0){
            if(b%2==0){
                a=a*a;
                b=b/2;
            }else{
                a=a*a*a;
                b=(b-1)/2;
            }


        }System.out.println(a);
    }
    
}
