import java.util.Scanner;
public class Recursion3 {
    public static void NaturalNum(int n,int i){
        if(i>n){
            return;
        }
        NaturalNum(n, i+1);
        System.out.println(i);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int i=1;
        NaturalNum(n, i);
        
    }
    
}
