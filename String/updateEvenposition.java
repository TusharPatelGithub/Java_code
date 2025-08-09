import java.util.Scanner;

public class updateEvenposition {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2="";
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)%2==0){
                s2=s2+'a';
            }else{
                s2=s2+s1.charAt(i);
            }
        }System.out.println(s2);
    }
    
}
