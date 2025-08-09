import java.util.Scanner;
public class pallindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value:");
        int n=sc.nextInt();
        int sum=0;int rem=0;int copy=n;
        while(n>0){
            rem=n%10;
            sum=sum*10+rem;
            n=n/10;
        }
        if(sum==copy){
            System.out.println(copy+" is a pallindrome number:");
        }else{
            System.out.println(copy+" is not a pallindrome number:");
        }
    }
    
}
