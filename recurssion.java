import java.util.Scanner;
public class recurssion {
    public static void Printsum(int n,String name,int i){
        if(i==n){
            return;

        }
        System.out.println(name);
        Printsum(n, name, i+1);

        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=0;
        String name="Tushar";
        Printsum(n, name, i);
        }
    }
    