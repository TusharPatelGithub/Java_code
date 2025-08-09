// Armstrong number
import java.util.*;
public class armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();int dub=n;
        int sum=0;
        int rem=0;
        int arm=0;
        int s=n;int p=0;
        while(s>0){
            int power=s%10;
            p++;
            s=s/10;
        }
        while(n>0){
            rem=n%10;
            sum+= Math.pow(rem,p);
            n=n/10;

        }
        if(dub==sum){
            System.out.println("Armstrong");
        }else{
            System.out.println("not armstrong");
        }
    }
        
    
}
