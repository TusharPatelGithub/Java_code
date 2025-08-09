import java.util.Scanner;

public class Gretest_Number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first value: ");
        int a=sc.nextInt();
        System.out.println("Enter the Second value: ");
        int b=sc.nextInt();
        System.out.println("Enter the third value: ");
        int c=sc.nextInt();
        if(a>b && a>c){
            System.out.println(a+ " is greater number: ");
        }
        else if( b>a && b>c){
            System.out.println(b+" is greatest number: ");
        }
        else
        {
            System.out.println(c+" is greater number: ");
        }
    }
    
}
