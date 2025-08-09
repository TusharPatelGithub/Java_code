import java.util.Scanner;
public class Recursion2 {
    public static void NaturalNum(int n,int i){
        if(i>n){
            return;
        }
        System.out.println(i);
        NaturalNum(n, i+1);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int i=1;
        NaturalNum(n, i);
        
    }
    
}
