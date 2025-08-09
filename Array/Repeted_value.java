import java.util.Scanner;

public class Repeted_value {
    static int repeated(int a[]){
        for (int i = 0; i < a.length; i++) {
            for (int j = i+1; j < a.length; j++) {
                if(a[i]==a[j]){
                   return a[i];
                }
            }
        }return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        for (int i = 0; i < a.length; i++) {
            a[i]=sc.nextInt();
        }System.out.println(repeated(a));
    }
}
