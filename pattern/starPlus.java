import java.util.Scanner;

public class starPlus {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the side:");
        int m=sc.nextInt();
        for(int i=1;i<=m;i++){
            for(int j=1;j<=m;j++){
                if(i==3||j==3){
                    System.out.print("*"+" ");
                }
                else{
                System.out.print(" "+ " ");
                }
            }
            System.out.println();
    }
    }
    
}
