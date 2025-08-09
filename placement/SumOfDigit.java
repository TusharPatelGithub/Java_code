import java.util.Scanner;

public class SumOfDigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int Rem=0;
        while(n>0){
            Rem=n%10;
            sum=sum+Rem;
            n=n/10;
        }
        System.out.println(sum);
    }
    
}
