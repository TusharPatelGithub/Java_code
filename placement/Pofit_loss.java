import java.util.Scanner;

public class Pofit_loss {
    public static void main(String[] args) {
        Scanner x=new Scanner(System.in);
        System.out.println("Enter the cost price:");
        int cp=x.nextInt();
        System.out.println("Enter the selling price: ");
        int sp=x.nextInt();
        if(sp>cp){
            int profit=sp-cp;
            System.out.println("Customer had made profit of :"+profit);
        }else {
            int loss=cp-sp;
            System.out.println("customer had made loss :"+loss);
            
        }
    }
    
}
