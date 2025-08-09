import java.util.Scanner;

public class maze {
    public static int print(int row,int column,int m,int n){
        if(row==m || column==n){
            return 1;
        }
        int rightWays=print(row, column+1, m, n);
        int downWays=print(row+1, column, m, n);
        return rightWays+downWays;


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter m,n : ");
        int m=sc.nextInt();
        int n=sc.nextInt();
        System.out.println(print(1,1,m,n));

    }
    
}
