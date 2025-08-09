import java.util.Scanner;

public class power {
    public static int pow(int a,int b){ //Time complexity O(n)
        if(b==0){
            return 1;

        }
        return a*pow(a,b-1);

    }
    public static int pow2(int a,int b){ //time complexity {O(log (n))}
        if(b==0){

          return 1;
        }
        int ans=pow2(a,b/2);
        if(b%2==0){
            return ans=ans*ans;
        }else{
            return ans*ans*a;
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the base value:");
        int a=sc.nextInt();
        System.out.println("Enter the power value: ");
        int b=sc.nextInt();
        
        System.out.println(pow2(a,b));
        
    }
    
}
