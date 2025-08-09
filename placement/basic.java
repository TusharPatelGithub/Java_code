import java.util.Scanner;

public class basic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        if(x<=0){
            x=x*-1;
            System.out.println(x);
        }
        else{
            System.out.println("already in absolute: "+x);
        }

    }
    
}
