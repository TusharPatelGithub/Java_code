import java.util.Scanner;

public class Profit_Loss {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=0;
        System.out.println("Enter Cost price: ");
        int cp=sc.nextInt();
        System.out.println("Enter Selling price: ");
        int sp=sc.nextInt();
        if(sp>cp){
            a=sp-cp;
            System.out.println("profit= "+a);
        }else if(cp>sp){
            a=cp-sp;
            System.out.println("Loss = "+a);
        }else{
            System.out.println("The customer has no profit no loss: ");
        }
    }
    
}
