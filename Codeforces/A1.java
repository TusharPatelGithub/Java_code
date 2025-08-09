import java.util.Scanner;

public class A1 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the length and breadth: ");
        int m=sc.nextInt();
        int n=sc.nextInt();
        int area_rec=m*n;
        System.out.println("Enter the length of a granite:");
        int a=sc.nextInt();
        int area_granite=a*a;
        if(area_rec%area_granite==0){
            System.out.println();
        }

    }
    
}
