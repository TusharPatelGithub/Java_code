import java.util.Scanner;
public class vowel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String vowel="";
        String cons="";
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowel=vowel+ch;
            }else{
                cons=cons+ch;
            }
        }
        System.out.println(vowel);
        System.out.println(cons);
    }
    
}
