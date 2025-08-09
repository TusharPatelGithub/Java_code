import java.util.*;
public class test {
    public static int sum(int a,int b){
        if(b==0){
            return 1;
        }
        return a*sum(a, b-1);
        
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println(sum(a,b));
    }
    
}
