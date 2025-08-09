import java.util.Scanner;

public class Bubble_Decresing {
    public static void print(int n[]){
        for (int i = 0; i < n.length; i++) {
            System.out.print(n[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n[]=new int[5];
        for (int i = 0; i < n.length; i++) {
            n[i]=sc.nextInt();
        }
        for (int i = 0; i < n.length; i++) {
            for (int j = 0; j < n.length-i-1; j++) {
                if(n[j]<n[j+1]){
                    int temp=n[j];
                    n[j]=n[j+1];
                    n[j+1]=temp;
                }
            }
        }print(n);
    }
}
