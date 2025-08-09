import java.util.Scanner;

public class Rectangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int b=sc.nextInt();
        int a=l*b;
        System.out.println("Area of rectangle is: "+a);
        int p=2*(l+b);
        System.out.println("Perimeter of rectangle is: "+p);
        if(a>p){
            System.out.println("area of rectangle is greater than perimeter:");
        }else{
            System.out.println("Perimeter of rectsngle is greater than area: ");
        }
    }
    
}
