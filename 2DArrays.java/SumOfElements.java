import java.util.Scanner;

public class SumOfElements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no. of rows:");
        int m=sc.nextInt();
        System.out.println("Enter the number of column:");
        int n=sc.nextInt();
        int sum=0;
        int arr[][]=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                sum=sum+arr[i][j];   
            }
        }
        System.out.println(sum);
    }
    
}
