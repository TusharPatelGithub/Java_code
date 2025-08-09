import java.util.Scanner;

public class Alphabet_Square {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the side:");
        int m=sc.nextInt();
        for(int i=1;i<=m;i++){
            for(int j=1;j<=m;j++){
                System.out.print((char)(64+j)+" ");
            }
            System.out.println();
    }
    }
    
}
