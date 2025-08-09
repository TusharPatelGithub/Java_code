import java.util.Scanner;
public class towelcase {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String str="";
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            if(ch>='A'&&ch<='Z'){
                ch=(char)(ch+32);
                str=str+ch;
            }else if(ch>='a'&&ch<='z'){
                ch=(char)(ch-32);
                str=str+ch;
            }

        }
        System.out.println(str);
    }
    
}
