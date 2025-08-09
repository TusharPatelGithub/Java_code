import java.util.Scanner;

public class subset {
    public static void printsubset(int i,String s,String a ) {
        if(i==s.length()){
            System.out.println(a);
            return;
        }
        char ch=s.charAt(i);
        printsubset(i+1, s, a+ch);
        printsubset(i+1, s, a);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        printsubset(0,s,"");
    }
    
}
